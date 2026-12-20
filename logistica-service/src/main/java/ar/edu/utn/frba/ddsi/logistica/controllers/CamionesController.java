package ar.edu.utn.frba.ddsi.logistica.controllers;

import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionResponse;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionTrackingInput;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionUpdateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.EstadoFlotaResponse;
import ar.edu.utn.frba.ddsi.logistica.services.CamionesService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-logistica/camiones")
public class CamionesController {
  private final CamionesService camionesService;

  public CamionesController(
      CamionesService camionesService
  ) {
    this.camionesService = camionesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<CamionResponse> crearCamion(
      @Valid @RequestBody CamionCreateRequest req
  ) {
    CamionResponse camionResponse = camionesService.crearCamion(req);
    return ResponseEntity.status(HttpStatus.CREATED).body(camionResponse);
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE', 'BENEFICIARIO')")
  public ResponseEntity<CamionResponse> obtenerCamion(@PathVariable String id) {
    CamionResponse camionResponse = camionesService.obtenerCamion(id);
    return ResponseEntity.ok(camionResponse);
  }

  @GetMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Page<CamionResponse>> obtenerCamiones(
      @PageableDefault(page = 0, size = 10, sort = "patente") Pageable pageable
  ) {
    Page<CamionResponse> camionesResponses = camionesService.obtenerCamiones(pageable);
    return ResponseEntity.ok(camionesResponses);
  }

  @GetMapping("/estado-flota")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<EstadoFlotaResponse> obtenerEstadoFlota() {
    EstadoFlotaResponse estadoFlotaResponse = camionesService.obtenerEstadoFlota();
    return ResponseEntity.ok(estadoFlotaResponse);
  }

  @PutMapping("/{id}")
  public ResponseEntity<CamionResponse> actualizarCamion(
      @PathVariable String id,
      @Valid @RequestBody CamionUpdateRequest req
  ) {
    CamionResponse camionResponse = camionesService.actualizarCamion(id, req);
    return ResponseEntity.ok(camionResponse);
  }

  @PatchMapping("/{id}/ubicacion")
  @PreAuthorize("hasRole('ADMINISTRADOR')") // TODO: PARA PENSAR
  public ResponseEntity<Void> actualizarUbicacionCamion(
      @PathVariable String id,
      @Valid @RequestBody CamionTrackingInput req
  ) {
    camionesService.actualizarUbicacionCamion(id, req);
    return ResponseEntity.noContent().build();
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> eliminarCamionPorId(@PathVariable String id) {
    camionesService.eliminarCamionPorId(id);
    return ResponseEntity.noContent().build();
  }
}
