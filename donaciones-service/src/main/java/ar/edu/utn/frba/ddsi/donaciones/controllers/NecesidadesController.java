package ar.edu.utn.frba.ddsi.donaciones.controllers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadUpdateRequest;
import ar.edu.utn.frba.ddsi.donaciones.services.NecesidadesService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-donaciones/necesidades")
public class NecesidadesController {
  private final NecesidadesService necesidadesService;

  public NecesidadesController(
      NecesidadesService necesidadesService
  ) {
    this.necesidadesService = necesidadesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasAnyRole('BENEFICIARIO', 'ADMINISTRADOR')")
  public ResponseEntity<NecesidadResponse> crearNecesidad(
      @Valid @RequestBody NecesidadCreateRequest necesidadCreateRequest
  ) {
    NecesidadResponse necesidadResponse = necesidadesService.crearNecesidad(necesidadCreateRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(necesidadResponse);
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('BENEFICIARIO', 'ADMINISTRADOR')")
  public ResponseEntity<NecesidadResponse> obtenerNecesidadPorId(@PathVariable String id) {
    NecesidadResponse necesidadResponse = necesidadesService.obtenerNecesidadPorId(id);
    return ResponseEntity.ok(necesidadResponse);
  }

  @GetMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<List<NecesidadResponse>> obtenerNecesidades() {
    List<NecesidadResponse> response = necesidadesService.obtenerNecesidades();
    return ResponseEntity.ok(response);
  }

  @PatchMapping("/{id}")
  @PreAuthorize("hasAnyRole('BENEFICIARIO', 'ADMINISTRADOR')")
  public ResponseEntity<NecesidadResponse> actualizarNecesidadPorId(
      @PathVariable String id,
      @Valid @RequestBody NecesidadUpdateRequest necesidadUpdateRequest
  ) {
    NecesidadResponse necesidadResponse = necesidadesService.actualizarNecesidadPorId(id, necesidadUpdateRequest);
    return ResponseEntity.ok(necesidadResponse);
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('BENEFICIARIO', 'ADMINISTRADOR')")
  public ResponseEntity<Void> eliminarNecesidadPorId(@PathVariable String id) {
    necesidadesService.eliminarNecesidadPorId(id);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/renovar-recurrentes")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> renovarNecesidadesRecurrentes(
      @RequestParam(required = false) String fechaReferencia
  ) {
    java.time.LocalDate fecha = fechaReferencia != null 
        ? java.time.LocalDate.parse(fechaReferencia) 
        : java.time.LocalDate.now();
    necesidadesService.renovarNecesidadesRecurrentes(fecha);
    return ResponseEntity.noContent().build();
  }
}
