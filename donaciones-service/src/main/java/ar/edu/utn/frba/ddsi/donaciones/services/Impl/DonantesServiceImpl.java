package ar.edu.utn.frba.ddsi.donaciones.services.Impl;

import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.DonacionSegmentadaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteHumanoCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteJuridicoCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteProfileResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import ar.edu.utn.frba.ddsi.donaciones.events.publishers.DonanteEventPublisher;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.DataConflictException;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.donaciones.mappers.DonacionSegmentadaMapper;
import ar.edu.utn.frba.ddsi.donaciones.mappers.DonanteMapper;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonacionesSegmentadasRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonantesRepository;
import ar.edu.utn.frba.ddsi.donaciones.services.DonantesService;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DonantesServiceImpl implements DonantesService {
  private final DonantesRepository donantesRepository;
  private final DonacionesSegmentadasRepository donacionesSegmentadasRepository;
  private final DonanteMapper donanteMapper;
  private final DonacionSegmentadaMapper donacionSegmentadaMapper;
  private final DonanteEventPublisher donanteEventPublisher;

  public DonantesServiceImpl(
      DonantesRepository donantesRepository,
      DonacionesSegmentadasRepository donacionesSegmentadasRepository,
      DonanteMapper donanteMapper,
      DonacionSegmentadaMapper donacionSegmentadaMapper,
      DonanteEventPublisher donanteEventPublisher
  ) {
    this.donantesRepository = donantesRepository;
    this.donacionesSegmentadasRepository = donacionesSegmentadasRepository;
    this.donanteMapper = donanteMapper;
    this.donanteEventPublisher = donanteEventPublisher;
    this.donacionSegmentadaMapper = donacionSegmentadaMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public DonanteResponse crearDonanteHumano(String usuarioId, DonanteHumanoCreateRequest req) {
    donantesRepository.findByEmail(req.email() != null ? req.email().trim().toLowerCase() : "")
        .ifPresent(d -> { throw new DataConflictException("El correo electrónico ya se encuentra registrado."); });
    Donante donante = donanteMapper.toEntity(usuarioId, req);
    Donante donanteGuardado = donantesRepository.save(donante);
    donanteEventPublisher.publicarDonanteCreado(donanteGuardado, req.telefono(), req.medioContactoPredeterminado(), null);
    return donanteMapper.toResponse(donante);
  }

  @Override
  @Transactional
  public DonanteResponse crearDonanteJuridico(String usuarioId, DonanteJuridicoCreateRequest req) {
    donantesRepository.findByEmail(req.email() != null ? req.email().trim().toLowerCase() : "")
        .ifPresent(d -> { throw new DataConflictException("El correo electrónico ya se encuentra registrado."); });
    Donante donante = donanteMapper.toEntity(usuarioId, req);
    Donante donanteGuardado = donantesRepository.save(donante);
    donanteEventPublisher.publicarDonanteCreado(donanteGuardado, req.telefono(), req.medioContactoPredeterminado(), req.correosRepresentantes());
    return donanteMapper.toResponse(donante);
  }

  @Override
  @Transactional(readOnly = true)
  public DonanteResponse obtenerDonantePorId(String id) {
    return donantesRepository.findById(id)
        .map(donanteMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donante con ID: " + id));
  }

  @Override
  @Transactional(readOnly = true)
  public DonanteResponse obtenerDonantePorEmail(String email) {
    return donantesRepository.findByEmail(email)
        .map(donanteMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donante con email: " + email));
  }

  @Override
  @Transactional(readOnly = true)
  public DonanteProfileResponse obtenerDonantePorUsuarioId(String usuarioId) {
    Donante donante = donantesRepository.findByUsuarioId(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donante con usuarioId: " + usuarioId));
    return new DonanteProfileResponse(
        donante.getId(),
        donante.getUsuarioId(),
        donante.getNombre(),
        donante.getEmail()
    );
  }

  @Override
  @Transactional(readOnly = true)
  public List<DonanteResponse> obtenerDonantes() {
    return donantesRepository.findAll().stream()
        .map(donanteMapper::toResponse)
        .collect(Collectors.toList());
  }

  @Override
  @Transactional(readOnly = true)
  public Page<DonacionSegmentadaResponse> obtenerDonacionesSegmentadasPorUsuarioId(
      String usuarioId,
      EstadoDonacion estadoDonacion,
      String categoriaId,
      String subcategoriaId,
      Pageable pageable
  ) {
    Donante donante = donantesRepository.findByUsuarioId(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró perfil de donante para el usuario:" + usuarioId));
    return donacionesSegmentadasRepository
        .findByDonanteYFiltros(donante.getId(), estadoDonacion, categoriaId, subcategoriaId, pageable)
        .map(donacionSegmentadaMapper::toResponse);
  }

  @Override
  public void vincularUsuarioDonantePorId(String id, String usuarioId) {
    Donante donante = donantesRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donante con ID: " + id));
    donante.setUsuarioId(usuarioId);
    donantesRepository.save(donante);
  }

  @Override
  @Transactional
  public void incentivarDonantesInactivos(int cantidadDiasInactividad) {
    LocalDate fechaLimite = LocalDate.now().minusDays(cantidadDiasInactividad);
    List<Donante> donantesInactivos = donantesRepository.findByFechaUltimaInteraccionBefore(fechaLimite);

    for (Donante donante : donantesInactivos) {
      donanteEventPublisher.publicarDonanteInactivo(donante);
    }
  }

  @Override
  public void eliminarDonantePorId(String id) {
    Donante donante = donantesRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donante activo con ID: " + id));
    donante.eliminar();
    donantesRepository.save(donante);
  }
}
