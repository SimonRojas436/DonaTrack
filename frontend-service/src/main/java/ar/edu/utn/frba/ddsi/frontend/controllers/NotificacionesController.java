package ar.edu.utn.frba.ddsi.frontend.controllers;

import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import ar.edu.utn.frba.ddsi.frontend.services.NotificacionesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notificaciones")
public class NotificacionesController {
  private final NotificacionesService notificacionesService;

  public NotificacionesController(
      NotificacionesService notificacionesService
  ) {
    this.notificacionesService = notificacionesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping("/{notificacionId}/leer")
  public ResponseEntity<Void> marcarNotificacionComoLeida(
      @PathVariable("notificacionId") String notificacionId
  ) {
    try {
      notificacionesService.marcarNotificacionComoLeida(notificacionId);
      return ResponseEntity.ok().build();
    } catch (ServiceNotAvailableException e) {
      return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
    }
  }
}