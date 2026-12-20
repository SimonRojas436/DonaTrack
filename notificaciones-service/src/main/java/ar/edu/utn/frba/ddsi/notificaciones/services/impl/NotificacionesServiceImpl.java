package ar.edu.utn.frba.ddsi.notificaciones.services.impl;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionCreateRequest;
import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionResponse;
import ar.edu.utn.frba.ddsi.notificaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.notificaciones.mappers.NotificacionMapper;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.Destinatario;
import ar.edu.utn.frba.ddsi.notificaciones.entities.notificaciones.Notificacion;
import ar.edu.utn.frba.ddsi.notificaciones.entities.notificadores.Notificador;
import ar.edu.utn.frba.ddsi.notificaciones.repository.DestinatarioRepository;
import ar.edu.utn.frba.ddsi.notificaciones.repository.NotificacionesRepository;
import ar.edu.utn.frba.ddsi.notificaciones.services.NotificacionesService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificacionesServiceImpl implements NotificacionesService {
  private final NotificacionesRepository notificacionesRepository;
  private final DestinatarioRepository destinatarioRepository;
  private final NotificacionMapper notificacionMapper;
  private final Notificador notificador;

  public NotificacionesServiceImpl(
      NotificacionesRepository notificacionesRepository,
      DestinatarioRepository destinatarioRepository,
      NotificacionMapper notificacionMapper,
      Notificador notificador
  ) {
    this.notificacionesRepository = notificacionesRepository;
    this.destinatarioRepository = destinatarioRepository;
    this.notificacionMapper = notificacionMapper;
    this.notificador = notificador;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public NotificacionResponse crearNotificacion(NotificacionCreateRequest req) {
    Destinatario destinatario = destinatarioRepository.findById(req.destinatarioId())
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró destinatario con ID: " + req.destinatarioId()));
    Notificacion notificacion = notificacionMapper.toEntity(req, destinatario);
    notificador.enviar(notificacion);
    Notificacion notificacionGuardada = notificacionesRepository.save(notificacion);
    return notificacionMapper.toResponse(notificacionGuardada);
  }

  @Override
  @Transactional
  public void marcarNotificacionComoLeida(String id) {
    Notificacion notificacion = notificacionesRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró notificación con ID: " + id));
    notificacion.marcarComoLeida();
    notificacionesRepository.save(notificacion);
  }
}
