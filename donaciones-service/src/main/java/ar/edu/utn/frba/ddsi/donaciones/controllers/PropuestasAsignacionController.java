package ar.edu.utn.frba.ddsi.donaciones.controllers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.asignaciones.propuestaAsignacion.AceptarPropuestaAsignacionRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.asignaciones.propuestaAsignacion.PropuestaAsignacionResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.EstadoAsignacion;
import ar.edu.utn.frba.ddsi.donaciones.services.PropuestasAsignacionService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-donaciones/propuestas-asignacion")
public class PropuestasAsignacionController {
  private final PropuestasAsignacionService propuestasAsignacionService;

  public PropuestasAsignacionController(
      PropuestasAsignacionService propuestasAsignacionService
  ) {
    this.propuestasAsignacionService = propuestasAsignacionService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<PropuestaAsignacionResponse> obtenerPropuestaAsignacionPorId(@PathVariable String id) {
    PropuestaAsignacionResponse propuestaAsignacionResponse = propuestasAsignacionService.obtenerPropuestaAsignacionPorId(id);
    return ResponseEntity.ok(propuestaAsignacionResponse);
  }

  @GetMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Page<PropuestaAsignacionResponse>> obtenerPropuestasAsignacion(
      @RequestParam(required = false) EstadoAsignacion estado,
      @PageableDefault(page = 0, size = 10) Pageable pageable
  ) {
    Page<PropuestaAsignacionResponse> propuestaAsignacionResponses = propuestasAsignacionService.obtenerPropuestasAsignacion(estado, pageable);
    return ResponseEntity.ok(propuestaAsignacionResponses);
  }

  @PostMapping("/{id}/aceptada")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<PropuestaAsignacionResponse> aceptarPropuestaAsignacionPorId(
      @PathVariable String id,
      @Valid @RequestBody AceptarPropuestaAsignacionRequest req
  ) {
    PropuestaAsignacionResponse propuestaAsignacionResponses = propuestasAsignacionService.aceptarPropuestaAsignacionPorId(id, req);
    return ResponseEntity.ok(propuestaAsignacionResponses);
  }
}
