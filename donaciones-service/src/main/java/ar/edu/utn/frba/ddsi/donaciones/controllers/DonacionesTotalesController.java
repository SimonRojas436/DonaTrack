package ar.edu.utn.frba.ddsi.donaciones.controllers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesTotales.DonacionTotalCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesTotales.DonacionTotalResponse;
import ar.edu.utn.frba.ddsi.donaciones.services.DonacionesTotalesService;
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
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-donaciones/donaciones-totales")
public class DonacionesTotalesController {
  private final DonacionesTotalesService donacionesService;

  public DonacionesTotalesController(
      DonacionesTotalesService donacionesService
  ) {
    this.donacionesService = donacionesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<DonacionTotalResponse> crearDonacion(
      @Valid @RequestBody DonacionTotalCreateRequest donacionTotalCreateRequest
  ) {
    DonacionTotalResponse response = donacionesService.crearDonacion(donacionTotalCreateRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('DONANTE', 'ADMINISTRADOR')")
  public ResponseEntity<DonacionTotalResponse> obtenerDonacionPorId(@PathVariable String id) {
    DonacionTotalResponse response = donacionesService.obtenerDonacionPorId(id);
    return ResponseEntity.ok(response);
  }

  @GetMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<List<DonacionTotalResponse>> obtenerDonaciones() {
    List<DonacionTotalResponse> response = donacionesService.obtenerDonaciones();
    return ResponseEntity.ok(response);
  }
}