package ar.edu.utn.frba.ddsi.logistica.controllers;

import ar.edu.utn.frba.ddsi.logistica.dtos.rutas.RutaResponse;
import ar.edu.utn.frba.ddsi.logistica.services.RutasService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-logistica/rutas")
public class RutasController {
  private final RutasService rutasService;

  public RutasController(
      RutasService rutasService
  ) {
    this.rutasService = rutasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<RutaResponse> obtenerRutaPorId(@PathVariable String id) {
    RutaResponse rutaResponse = rutasService.obtenerRutaPorId(id);
    return ResponseEntity.ok(rutaResponse);
  }

  @GetMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<List<RutaResponse>> obtenerRutas() {
    List<RutaResponse> rutasResponses = rutasService.obtenerRutas();
    return ResponseEntity.ok(rutasResponses);
  }
}
