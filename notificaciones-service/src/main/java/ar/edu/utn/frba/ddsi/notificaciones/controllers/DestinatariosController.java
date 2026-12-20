package ar.edu.utn.frba.ddsi.notificaciones.controllers;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.destinatarios.DestinatarioCreateRequest;
import ar.edu.utn.frba.ddsi.notificaciones.dtos.destinatarios.DestinatarioResponse;
import ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones.NotificacionResponse;
import ar.edu.utn.frba.ddsi.notificaciones.services.DestinatariosService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-notificaciones/destinatarios")
public class DestinatariosController {
  private final DestinatariosService destinatariosService;

  public DestinatariosController(DestinatariosService destinatariosService) {
    this.destinatariosService = destinatariosService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<DestinatarioResponse> crearDestinatario(
      @Valid @RequestBody DestinatarioCreateRequest req
  ) {
    DestinatarioResponse response = destinatariosService.crearDestinatario(req);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<List<DestinatarioResponse>> obtenerDestinatarios() {
    List<DestinatarioResponse> destinatariosResponses = destinatariosService.obtenerDestinatarios();
    return ResponseEntity.ok(destinatariosResponses);
  }

  @GetMapping("/mis-notificaciones")
  @PreAuthorize("hasAnyRole('DONANTE', 'BENEFICIARIO')")
  public ResponseEntity<Page<NotificacionResponse>> obtenerNotificacionesNoLeidasPorUsuarioId(
      Authentication authentication,
      @PageableDefault(page = 0, size = 10, sort = "fechaEmision", direction = Sort.Direction.DESC) Pageable pageable
  ) {
    String usuarioId = authentication.getName();
    Page<NotificacionResponse> notificacionesResponses = destinatariosService.obtenerNotificacionesNoLeidasPorUsuarioId(usuarioId, pageable);
    return ResponseEntity.ok(notificacionesResponses);
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> eliminarDestinatarioPorId(@PathVariable String id) {
    destinatariosService.eliminarDestinatarioPorId(id);
    return ResponseEntity.noContent().build();
  }

  @DeleteMapping("/{id}/medios-contacto/{medioContactoId}")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public ResponseEntity<Void> eliminarMedioContacto(
      @PathVariable String id,
      @PathVariable String medioContactoId
  ) {
    destinatariosService.eliminarMedioContactoPorId(id, medioContactoId);
    return ResponseEntity.noContent().build();
  }
}