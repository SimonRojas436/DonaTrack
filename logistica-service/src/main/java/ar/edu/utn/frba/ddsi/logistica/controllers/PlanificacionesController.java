package ar.edu.utn.frba.ddsi.logistica.controllers;

import ar.edu.utn.frba.ddsi.logistica.dtos.planificaciones.PlanificacionResponse;
import ar.edu.utn.frba.ddsi.logistica.services.PlanificacionService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-logistica/planificaciones")
public class PlanificacionesController {
  private final PlanificacionService planificacionService;

  public PlanificacionesController(
      PlanificacionService planificacionService
  ) {
    this.planificacionService = planificacionService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> crearPlanificacion() {
    planificacionService.crearPlanificacion();
    return ResponseEntity.status(HttpStatus.CREATED).build();
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<PlanificacionResponse> obtenerPlanificacionPorId(@PathVariable String id) {
    PlanificacionResponse planificacionResponse = planificacionService.obtenerPlanificacionPorId(id);
    return ResponseEntity.ok(planificacionResponse);
  }

  @GetMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<List<PlanificacionResponse>> obtenerPlanificaciones() {
    List<PlanificacionResponse> planificacionesResponses = planificacionService.obtenerPlanificaciones();
    return ResponseEntity.status(HttpStatus.OK).body(planificacionesResponses);
  }
}
