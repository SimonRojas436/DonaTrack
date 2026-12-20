package ar.edu.utn.frba.ddsi.logistica.services.impl;

import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaTrasladoBatchRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaEntregadaRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaFallidaRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaResponse;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregasBeneficiarioResponse;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.EstadoEntrega;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Ruta;
import ar.edu.utn.frba.ddsi.logistica.events.publishers.EntregaEventPublisher;
import ar.edu.utn.frba.ddsi.logistica.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.logistica.mappers.EntregaMapper;
import ar.edu.utn.frba.ddsi.logistica.repositories.CamionesRepository;
import ar.edu.utn.frba.ddsi.logistica.repositories.EntregasRepository;
import ar.edu.utn.frba.ddsi.logistica.repositories.RutasRepository;
import ar.edu.utn.frba.ddsi.logistica.services.EntregasService;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EntregasServiceImpl implements EntregasService {
  private final EntregasRepository entregasRepository;
  private final EntregaMapper entregaMapper;
  private final EntregaEventPublisher entregaEventPublisher;
  private final CamionesRepository camionesRepository;
  private final RutasRepository rutasRepository;
  private String trackingBaseUrl;

  public EntregasServiceImpl(
      EntregasRepository entregasRepository,
      EntregaMapper entregaMapper,
      EntregaEventPublisher entregaEventPublisher,
      CamionesRepository camionesRepository,
      RutasRepository rutasRepository,
      @Value("${tpa.frontend.tracking-url}") String trackingBaseUrl
  ) {
    this.entregasRepository = entregasRepository;
    this.entregaMapper = entregaMapper;
    this.entregaEventPublisher = entregaEventPublisher;
    this.camionesRepository = camionesRepository;
    this.rutasRepository = rutasRepository;
    this.trackingBaseUrl = trackingBaseUrl;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public EntregaResponse crearEntrega(EntregaCreateRequest req) {
    Entrega entrega = entregaMapper.toEntity(req);
    Entrega entregaGuardada = entregasRepository.save(entrega);
    return entregaMapper.toResponse(entregaGuardada);
  }

  @Override
  @Transactional(readOnly = true)
  public EntregaResponse obtenerEntregaPorId(String entregaId) {
    return entregasRepository.findById(entregaId)
        .map(entregaMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró entrega con ID: " + entregaId));
  }

  @Override
  @Transactional(readOnly = true)
  public List<EntregaResponse> obtenerEntregas() {
    return entregasRepository.findAll().stream()
        .map(entregaMapper::toResponse)
        .toList();
  }

  @Override
  @Transactional(readOnly = true)
  public List<EntregaResponse> obtenerEntregasEnTrasladoPorDonante(String donanteId) {
    return entregasRepository.findByDonanteIdAndEstado(donanteId, EstadoEntrega.EN_TRASLADO)
        .stream()
        .map(entregaMapper::toResponse)
        .toList();
  }

  @Override
  @Transactional(readOnly = true)
  public List<EntregaResponse> obtenerEntregasEnTrasladoPorBeneficiario(String beneficiarioId) {
    return entregasRepository.findByBeneficiarioIdAndEstado(beneficiarioId, EstadoEntrega.EN_TRASLADO)
        .stream()
        .map(entregaMapper::toResponse)
        .toList();
  }

  @Override
  @Transactional(readOnly = true)
  public List<EntregasBeneficiarioResponse> obtenerEntregasPorBeneficiario(int limit) {
    int safeLimit = Math.max(1, Math.min(limit, 200));

    Map<String, List<EntregaResponse>> agrupadas = entregasRepository.findAll().stream()
        .filter(e -> e.getEstadoEntrega() == EstadoEntrega.ENTREGADA &
            e.getDestino() != null && e.getDestino().getBeneficiarioId() != null)
        .collect(Collectors.groupingBy(e -> e.getDestino().getBeneficiarioId(), Collectors.mapping(entregaMapper::toResponse, Collectors.toList())));

    return agrupadas.entrySet().stream()
        .limit(safeLimit).map(e -> new EntregasBeneficiarioResponse(e.getKey(), e.getValue()))
        .toList();
  }

  @Override
  @Transactional
  public void registrarTrasladoEntregas(EntregaTrasladoBatchRequest req) {
    String patenteNormalizada = req.patenteCamion().trim().toUpperCase();
    List<Entrega> entregas = entregasRepository.findAllById(req.entregaIds());
    if (entregas.size() != req.entregaIds().size()) {
      throw new ResourceNotFoundException("Una o más entregas no fueron encontradas en el sistema");
    }
    entregas.forEach(e -> {
      e.iniciarRuta(patenteNormalizada);
      String urlMapa = trackingBaseUrl + "/" + e.getDonacionId();
      entregaEventPublisher.publicarTrasladoEntrega(e, urlMapa);
    });
    entregasRepository.saveAll(entregas);
  }

  @Override
  @Transactional
  public void registrarExitoEntregaPorId(String entregaId, EntregaEntregadaRequest req) {
    Entrega entrega = entregasRepository.findById(entregaId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró entrega con ID: " + entregaId));
    Camion camion = entrega.getCamion();
    String patente = camion != null ? camion.getPatente() : null;
    entrega.registrarExitoEntrega(req.urlFotos());
    Entrega entregaGuardada = entregasRepository.save(entrega);
    entregaEventPublisher.publicarExitoEntrega(entregaGuardada, patente, req.urlFotos());
    verificarYLiberarCamion(camion);
  }

  @Override
  @Transactional
  public void registrarFalloEntregaPorId(String entregaId, EntregaFallidaRequest req) {
    Entrega entrega = entregasRepository.findById(entregaId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró entrega con ID: " + entregaId));
    Camion camion = entrega.getCamion();
    entrega.registrarFalloEntrega();
    Entrega entregaGuardada = entregasRepository.save(entrega);
    entregaEventPublisher.publicarFalloEntrega(entregaGuardada, req.motivo());
    verificarYLiberarCamion(camion);
  }

  @Override
  @Transactional
  public void registrarExitoEntregaPorDonacionId(String donacionId, EntregaEntregadaRequest req) {
    Entrega entrega = entregasRepository.findByDonacionId(donacionId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró entrega con donacionId: " + donacionId));
    Camion camion = entrega.getCamion();
    String patente = camion != null ? camion.getPatente() : null;
    entrega.registrarExitoEntrega(req.urlFotos());
    Entrega entregaGuardada = entregasRepository.save(entrega);
    entregaEventPublisher.publicarExitoEntrega(entregaGuardada, patente, req.urlFotos());
    verificarYLiberarCamion(camion);
  }

  @Override
  @Transactional(readOnly = true)
  public EntregaResponse obtenerEntregaPorDonacionId(String donacionId) {
    return entregasRepository.findByDonacionId(donacionId)
        .map(entregaMapper::toResponse)
        .orElseThrow(() -> {
          return new ResourceNotFoundException("No se encontró entrega con donacionId: " + donacionId);
        });
  }

  private void verificarYLiberarCamion(Camion camion) {
    if (camion == null || camion.getId() == null) {
      return;
    }
    List<Ruta> rutasDelCamion = rutasRepository.findByCamionId(camion.getId());

    List<Entrega> todasLasEntregas = rutasDelCamion.stream()
        .flatMap(ruta -> ruta.getParadas().stream())
        .map(parada -> parada.getEntrega())
        .filter(entrega -> entrega != null)
        .toList();
    if (todasLasEntregas.isEmpty()) {
      return;
    }
    boolean todasCompletadas = todasLasEntregas.stream()
        .allMatch(e -> e.getEstadoEntrega() == EstadoEntrega.ENTREGADA || e.getEstadoEntrega() == EstadoEntrega.NO_RECIBIDA);
    if (todasCompletadas) {
      camion.marcarComoDisponible();
      camionesRepository.save(camion);
    }
  }
}
