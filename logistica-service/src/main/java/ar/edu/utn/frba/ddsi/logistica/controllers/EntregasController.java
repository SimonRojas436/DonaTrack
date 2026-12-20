package ar.edu.utn.frba.ddsi.logistica.controllers;

import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaTrasladoBatchRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaEntregadaRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaFallidaRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaResponse;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregasBeneficiarioResponse;
import ar.edu.utn.frba.ddsi.logistica.services.EntregasService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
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
@RequestMapping("/servicio-logistica/entregas")
public class EntregasController {
  private final EntregasService entregasService;

  public EntregasController(
      EntregasService entregasService
  ) {
    this.entregasService = entregasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<EntregaResponse> crearEntrega(
      @Valid @RequestBody EntregaCreateRequest req
  ) {
    EntregaResponse entregaResponse = entregasService.crearEntrega(req);
    return ResponseEntity.status(HttpStatus.CREATED).body(entregaResponse);
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE', 'BENEFICIARIO')")
  public ResponseEntity<EntregaResponse> obtenerEntregaPorId(@PathVariable String id) {
    EntregaResponse entregaResponse = entregasService.obtenerEntregaPorId(id);
    return ResponseEntity.ok(entregaResponse);
  }

  @GetMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<List<EntregaResponse>> obtenerEntregas() {
    List<EntregaResponse> entregasResponses = entregasService.obtenerEntregas();
    return ResponseEntity.ok(entregasResponses);
  }

  @GetMapping("en-traslado/donantes/{donanteId}")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public ResponseEntity<List<EntregaResponse>> obtenerEntregasEnTrasladoPorDonante(@PathVariable String donanteId) {
    List<EntregaResponse> entregasResponses = entregasService.obtenerEntregasEnTrasladoPorDonante(donanteId);
    return ResponseEntity.ok(entregasResponses);
  }

  @GetMapping("en-traslado/beneficiarios/{beneficiarioId}")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'BENEFICIARIO')")
  public ResponseEntity<List<EntregaResponse>> obtenerEntregasEnTrasladoPorBeneficiario(@PathVariable String beneficiarioId) {
    List<EntregaResponse> entregasResponses = entregasService.obtenerEntregasEnTrasladoPorBeneficiario(beneficiarioId);
    return ResponseEntity.ok(entregasResponses);
  }

  @GetMapping("/entregadas")
  public ResponseEntity<List<EntregasBeneficiarioResponse>> obtenerEntregasPorBeneficiario(
      @RequestParam(defaultValue = "50") int limit
  ) {
    List<EntregasBeneficiarioResponse> entregasBeneficiarioResponse = entregasService.obtenerEntregasPorBeneficiario(limit);
    return ResponseEntity.ok(entregasBeneficiarioResponse);
  }

  @PostMapping("/iniciar-ruta")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> iniciarRutaEntregas(
      @Valid @RequestBody EntregaTrasladoBatchRequest req
  ) {
    entregasService.registrarTrasladoEntregas(req);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/{id}/registrar-exito")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'BENEFICIARIO')")
  public ResponseEntity<Void> registrarExitoEntregaPorId(
      @PathVariable String id,
      @Valid @RequestBody EntregaEntregadaRequest req
  ) {
    entregasService.registrarExitoEntregaPorId(id, req);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/{id}/registrar-fallo")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'CHOFER')")
  public ResponseEntity<Void> registrarFalloEntregaPorId(
      @PathVariable String id,
      @Valid @RequestBody EntregaFallidaRequest req
  ) {
    entregasService.registrarFalloEntregaPorId(id, req);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/por-donacion/{donacionId}/registrar-exito")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'BENEFICIARIO')")
  public ResponseEntity<Void> registrarExitoEntregaPorDonacionId(
      @PathVariable String donacionId,
      @Valid @RequestBody EntregaEntregadaRequest req
  ) {
    entregasService.registrarExitoEntregaPorDonacionId(donacionId, req);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/por-donacion/{donacionId}")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE', 'BENEFICIARIO')")
  public ResponseEntity<EntregaResponse> obtenerEntregaPorDonacionId(@PathVariable String donacionId) {
    EntregaResponse entregaResponse = entregasService.obtenerEntregaPorDonacionId(donacionId);
    return ResponseEntity.ok(entregaResponse);
  }
}