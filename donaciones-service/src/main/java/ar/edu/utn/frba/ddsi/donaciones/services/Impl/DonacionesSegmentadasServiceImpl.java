package ar.edu.utn.frba.ddsi.donaciones.services.Impl;

import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.DonacionSegmentadaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.graphql.DonacionFilterInput;
import ar.edu.utn.frba.ddsi.donaciones.dtos.graphql.DonacionGqlResponse;
import ar.edu.utn.frba.ddsi.donaciones.events.publishers.DonacionSegmentadaEventPublisher;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.donaciones.mappers.DonacionSegmentadaMapper;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.EstadoAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.PropuestaAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignadores.AsignadorDonaciones;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonacionesSegmentadasRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.NecesidadesRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.PropuestasAsignacionRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA.DonacionSegmentadaSpecifications;
import ar.edu.utn.frba.ddsi.donaciones.services.DonacionesSegmentadasService;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DonacionesSegmentadasServiceImpl implements DonacionesSegmentadasService {
  private final DonacionesSegmentadasRepository donacionesSegmentadasRepository;
  private final DonacionSegmentadaMapper donacionSegmentadaMapper;
  private final NecesidadesRepository necesidadesRepository;
  private final AsignadorDonaciones asignadorDonaciones;
  private final PropuestasAsignacionRepository propuestasAsignacionRepository;
  private final DonacionSegmentadaEventPublisher donacionSegmentadaEventPublisher;
  private static final int GQL_DEFAULT_LIMIT = 100;

  public DonacionesSegmentadasServiceImpl(
      DonacionesSegmentadasRepository donacionesSegmentadasRepository,
      DonacionSegmentadaMapper donacionSegmentadaMapper,
      NecesidadesRepository necesidadesRepository,
      AsignadorDonaciones asignadorDonaciones,
      PropuestasAsignacionRepository propuestasAsignacionRepository,
      DonacionSegmentadaEventPublisher donacionSegmentadaEventPublisher
  ) {
    this.donacionesSegmentadasRepository = donacionesSegmentadasRepository;
    this.donacionSegmentadaMapper = donacionSegmentadaMapper;
    this.necesidadesRepository = necesidadesRepository;
    this.asignadorDonaciones = asignadorDonaciones;
    this.propuestasAsignacionRepository = propuestasAsignacionRepository;
    this.donacionSegmentadaEventPublisher = donacionSegmentadaEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public void ejecutarAlgoritmos() {
    cancelarAnterioresPropuestasAsignacion();

    Map<String, List<DonacionSegmentada>> donacionesPorSubcategoria = donacionesSegmentadasRepository
        .findByEstado(EstadoDonacion.EN_DEPOSITO).stream()
        .filter(d -> d.getSubcategoria() != null)
        .collect(Collectors.groupingBy(d -> d.getSubcategoria().getId()));

    List<PropuestaAsignacion> propuestasAsignacion = new ArrayList<>();

    donacionesPorSubcategoria.forEach((subcategoriaId, donacionesSegmentadas) -> {
      List<Necesidad> necesidades = necesidadesRepository
          .findBySubcategoriaIdAndSatisfecha(subcategoriaId, false);
      donacionesSegmentadas.forEach(d -> {
        PropuestaAsignacion propuestaAsignacion = asignadorDonaciones.ejecutarMatchmaking(d, necesidades);
        if (propuestaAsignacion != null && propuestaAsignacion.getNecesidadesSugeridas() != null && !propuestaAsignacion.getNecesidadesSugeridas().isEmpty()) {
          propuestasAsignacion.add(propuestaAsignacion);
        }
      });
    });

    propuestasAsignacionRepository.saveAll(propuestasAsignacion);
  }

  @Override
  @Transactional(readOnly = true)
  public List<DonacionSegmentadaResponse> obtenerDonacionesSegmentadas() {
    return donacionesSegmentadasRepository.findByEstado(EstadoDonacion.EN_DEPOSITO).stream()
        .map(donacionSegmentadaMapper::toResponse)
        .toList();
  }

  @Override
  @Transactional(readOnly = true)
  public Page<DonacionSegmentadaResponse> obtenerDonacionesSegmentadasVencidas(Pageable pageable) {
    return donacionesSegmentadasRepository.findByEstado(EstadoDonacion.VENCIDA, pageable)
        .map(donacionSegmentadaMapper::toResponse);
  }

  @Override
  public Page<DonacionSegmentadaResponse> obtenerDonacionesSegmentadasFallidas(Pageable pageable) {
    return donacionesSegmentadasRepository.findByEstado(EstadoDonacion.ENTREGA_FALLIDA, pageable)
        .map(donacionSegmentadaMapper::toResponse);
  }

  @Override
  @Transactional(readOnly = true)
  public List<DonacionSegmentadaResponse> obtenerDonacionesSegmentadasEntregadasRecientes() {
    return donacionesSegmentadasRepository.findTop3EntregadasRecientes().stream()
        .map(donacionSegmentadaMapper::toResponse)
        .toList();
  }

  @Override
  @Transactional
  public void registrarDonacionPreparadaPorId(String donacionId) {
    DonacionSegmentada donacionSegmentada = donacionesSegmentadasRepository.findById(donacionId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donación segmentada con ID: " + donacionId));
    donacionSegmentada.prepararParaEntrega();
    donacionesSegmentadasRepository.save(donacionSegmentada);
  }

  @Override
  @Transactional
  public void registrarDonacionInicioTrasladoPorId(String donacionId, String urlMapa) {
    DonacionSegmentada donacionSegmentada = donacionesSegmentadasRepository.findById(donacionId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donación segmentada con ID: " + donacionId));
    donacionSegmentada.despachar();
    donacionesSegmentadasRepository.save(donacionSegmentada);
  }

  @Override
  @Transactional
  public void registrarDonacionExitosaPorId(String donacionId, LocalDateTime fechaHora, String camionPatente) {
    System.out.println("=== DEBUG DonacionesSegmentadasServiceImpl.registrarDonacionExitosaPorId ===");
    System.out.println("donacionId: " + donacionId);
    System.out.println("fechaHora: " + fechaHora);
    System.out.println("camionPatente: " + camionPatente);

    DonacionSegmentada donacionSegmentada = donacionesSegmentadasRepository.findById(donacionId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donación segmentada con ID: " + donacionId));

    System.out.println("donacionSegmentada encontrada");
    System.out.println("donanteId: " + donacionSegmentada.getDonacionTotal().getDonante().getId());

    donacionSegmentada.entregar();
    donacionesSegmentadasRepository.save(donacionSegmentada);

    System.out.println("donacion marcada como entregada");
    System.out.println("publicando evento donacion-entregada...");

    donacionSegmentadaEventPublisher.publicarDonacionEntregada(donacionSegmentada, fechaHora);

    System.out.println("=== FIN DEBUG DonacionesSegmentadasServiceImpl ===");
  }

  @Override
  @Transactional
  public void registrarDonacionFallidaPorId(String donacionId, String motivo) {
    DonacionSegmentada donacionSegmentada = donacionesSegmentadasRepository.findById(donacionId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donación segmentada con ID: " + donacionId));
    donacionSegmentada.registrarFalloEntrega(motivo);
    donacionesSegmentadasRepository.save(donacionSegmentada);
  }

  @Override
  @Transactional
  public void registrarVencimientoDonacionSegmentadaPorId(String donacionId) {
    DonacionSegmentada donacionSegmentada = donacionesSegmentadasRepository.findById(donacionId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donación segmentada con ID: " + donacionId));
    donacionSegmentada.vencer();
    donacionesSegmentadasRepository.save(donacionSegmentada);
  }

  @Override
  @Transactional
  public void registrarEnDepositoDonacionSegmentadaPorId(String donacionId) {
    DonacionSegmentada donacionSegmentada = donacionesSegmentadasRepository.findById(donacionId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donación segmentada con ID: " + donacionId));
    donacionSegmentada.reingresarADeposito();
    donacionesSegmentadasRepository.save(donacionSegmentada);
  }

  @Override
  @Transactional(readOnly = true)
  public List<DonacionGqlResponse> buscarDonacionesConFiltros(DonacionFilterInput filter, Integer limit) {
    Specification<DonacionSegmentada> specification = DonacionSegmentadaSpecifications.conFiltros(filter);
    int effectiveLimit = (limit == null || limit <= 0) ? GQL_DEFAULT_LIMIT : limit;

    return donacionesSegmentadasRepository.findAll(specification).stream()
        .limit(effectiveLimit)
        .map(donacionSegmentadaMapper::toGqlResponse)
        .toList();
  }

  @Override
  @Transactional(readOnly = true)
  public DonacionGqlResponse obtenerDonacionGraphQLPorId(String id) {
    DonacionSegmentada donacionSegmentada = donacionesSegmentadasRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donación segmentada con ID: " + id));
    return donacionSegmentadaMapper.toGqlResponse(donacionSegmentada);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private void cancelarAnterioresPropuestasAsignacion() {
    List<PropuestaAsignacion> propuestasAsignacionPendientes = propuestasAsignacionRepository
        .findByEstado(EstadoAsignacion.PENDIENTE);

    if (!propuestasAsignacionPendientes.isEmpty()) {
      propuestasAsignacionPendientes.forEach(PropuestaAsignacion::rechazar);
      propuestasAsignacionRepository.saveAll(propuestasAsignacionPendientes);
    }
  }
}