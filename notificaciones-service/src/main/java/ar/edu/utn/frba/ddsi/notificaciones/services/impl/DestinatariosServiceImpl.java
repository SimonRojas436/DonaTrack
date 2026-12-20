package ar.edu.utn.frba.ddsi.notificaciones.services.impl;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.destinatarios.DestinatarioCreateRequest;
import ar.edu.utn.frba.ddsi.notificaciones.dtos.destinatarios.DestinatarioResponse;
import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionResponse;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.BeneficiarioCreadoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.CredencialesGeneradasEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.DonanteCreadoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.notificaciones.mappers.DestinatarioMapper;
import ar.edu.utn.frba.ddsi.notificaciones.mappers.NotificacionMapper;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.Destinatario;
import ar.edu.utn.frba.ddsi.notificaciones.repository.DestinatarioRepository;
import ar.edu.utn.frba.ddsi.notificaciones.repository.NotificacionesRepository;
import ar.edu.utn.frba.ddsi.notificaciones.services.DestinatariosService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DestinatariosServiceImpl implements DestinatariosService {
  private final DestinatarioRepository destinatarioRepository;
  private final NotificacionesRepository notificacionesRepository;
  private final DestinatarioMapper destinatarioMapper;
  private final NotificacionMapper notificacionMapper;

  public DestinatariosServiceImpl(
      DestinatarioRepository destinatarioRepository,
      NotificacionesRepository notificacionesRepository,
      DestinatarioMapper destinatarioMapper,
      NotificacionMapper notificacionMapper
  ) {
    this.destinatarioRepository = destinatarioRepository;
    this.notificacionesRepository = notificacionesRepository;
    this.destinatarioMapper = destinatarioMapper;
    this.notificacionMapper = notificacionMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public DestinatarioResponse crearDestinatario(DestinatarioCreateRequest req) {
    Destinatario destinatario = destinatarioMapper.toEntity(req);
    Destinatario destinatarioGuardado = destinatarioRepository.save(destinatario);
    return destinatarioMapper.toResponse(destinatarioGuardado);
  }

  @Override
  @Transactional
  public void crearDestinatario(DonanteCreadoEvent event) {
    crearDestinatario(destinatarioMapper.toRequest(event));
  }

  @Override
  @Transactional
  public void crearDestinatario(CredencialesGeneradasEvent event) {
    destinatarioRepository.findByEmail(event.email())
        .ifPresentOrElse(d -> d.actualizar(event.usuarioId(), event.nombre(), event.telefono()),
            () -> crearDestinatario(destinatarioMapper.toRequest(event))
        );
  }

  @Override
  @Transactional
  public void crearDestinatario(BeneficiarioCreadoEvent event) {
    crearDestinatario(destinatarioMapper.toRequest(event));
  }

  @Override
  @Transactional(readOnly = true)
  public List<DestinatarioResponse> obtenerDestinatarios() {
    return destinatarioRepository.findAll().stream()
        .map(destinatarioMapper::toResponse)
        .collect(Collectors.toList());
  }

  @Override
  @Transactional(readOnly = true)
  public Page<NotificacionResponse> obtenerNotificacionesNoLeidasPorUsuarioId(String usuarioId, Pageable pageable) {
    Destinatario destinatario = destinatarioRepository.findByUsuarioId(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró destinatario asociado al usuario: " + usuarioId));
    return notificacionesRepository.findByDestinatarioIdAndLeidaFalse(destinatario.getId(), pageable)
        .map(notificacionMapper::toResponse);
  }

  @Override
  @Transactional
  public void eliminarDestinatarioPorId(String id) {
    Destinatario destinatario = destinatarioRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró destinatario con ID: " + id));
    destinatario.eliminar();
    destinatarioRepository.save(destinatario);
  }

  @Override
  @Transactional
  public void eliminarMedioContactoPorId(String destinatarioId, String medioContactoId) {
    /*Destinatario destinatario = destinatarioRepository.findById(destinatarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró destinatario con ID: " + destinatarioId));
    destinatario.eliminarMedioContacto(medioContactoId);
    destinatarioRepository.save(destinatario);*/
  }
}
