package ar.edu.utn.frba.ddsi.notificaciones.controllers;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionCreateRequest;
import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionResponse;
import ar.edu.utn.frba.ddsi.notificaciones.services.NotificacionesService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-notificaciones/notificaciones")
public class NotificacionesController {
  private final NotificacionesService notificacionesService;

  public NotificacionesController(
      NotificacionesService notificacionesService
  ) {
    this.notificacionesService = notificacionesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<NotificacionResponse> crearNotificacion(
      @Valid @RequestBody NotificacionCreateRequest req
  ) {
    NotificacionResponse notificacionResponse = notificacionesService.crearNotificacion(req);
    return ResponseEntity.status(HttpStatus.CREATED).body(notificacionResponse);
  }

  @PostMapping("/{id}/leida")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE', 'BENEFICIARIO')")
  public ResponseEntity<Void> marcarNotificacionComoLeida(@PathVariable String id) {
    notificacionesService.marcarNotificacionComoLeida(id);
    return ResponseEntity.noContent().build();
  }
}
