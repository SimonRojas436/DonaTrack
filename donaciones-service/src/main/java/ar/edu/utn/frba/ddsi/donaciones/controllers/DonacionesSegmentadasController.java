package ar.edu.utn.frba.ddsi.donaciones.controllers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.DonacionSegmentadaResponse;
import ar.edu.utn.frba.ddsi.donaciones.services.DonacionesSegmentadasService;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-donaciones/donaciones-segmentadas")
public class DonacionesSegmentadasController {
  private final DonacionesSegmentadasService donacionesSegmentadasService;

  public DonacionesSegmentadasController(
      DonacionesSegmentadasService donacionesSegmentadasService
  ) {
    this.donacionesSegmentadasService = donacionesSegmentadasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping("/ejecucion-algoritmo")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> ejecutarAlgoritmos() {
    donacionesSegmentadasService.ejecutarAlgoritmos();
    return ResponseEntity.ok().build();
  }

  @PostMapping("/{id}/vencer")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> registrarVencimientoDonacionSegmentadaPorId(@PathVariable String id) {
    donacionesSegmentadasService.registrarVencimientoDonacionSegmentadaPorId(id);
    return ResponseEntity.ok().build();
  }

  @PostMapping("/{id}/reingresar")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> registrarEnDepositoDonacionSegmentadaPorId(@PathVariable String id) {
    donacionesSegmentadasService.registrarEnDepositoDonacionSegmentadaPorId(id);
    return ResponseEntity.ok().build();
  }

  @GetMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<List<DonacionSegmentadaResponse>> obtenerDonacionesSegmentadas() {
    List<DonacionSegmentadaResponse> donacionesSegmentadasResponse = donacionesSegmentadasService.obtenerDonacionesSegmentadas();
    return ResponseEntity.ok(donacionesSegmentadasResponse);
  }

  @GetMapping("/vencidas")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Page<DonacionSegmentadaResponse>> obtenerDonacionesSegmentadasVencidas(
      @PageableDefault(page = 0, size = 5, sort = "fechaHoraCreacion", direction = Sort.Direction.ASC) Pageable pageable
  ) {
    Page<DonacionSegmentadaResponse> donacionesSegmentadasResponse = donacionesSegmentadasService.obtenerDonacionesSegmentadasVencidas(pageable);
    return ResponseEntity.ok(donacionesSegmentadasResponse);
  }

  @GetMapping("/fallidas")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Page<DonacionSegmentadaResponse>> obtenerDonacionesSegmentadasFallidas(
      @PageableDefault(page = 0, size = 5, sort = "fechaHoraCreacion", direction = Sort.Direction.DESC) Pageable pageable
  ) {
    Page<DonacionSegmentadaResponse> fallidas = donacionesSegmentadasService.obtenerDonacionesSegmentadasFallidas(pageable);
    return ResponseEntity.ok(fallidas);
  }

  @GetMapping("/entregadas/recientes")
  public ResponseEntity<List<DonacionSegmentadaResponse>> obtenerDonacionesSegmentadasEntregadasRecientes() {
    List<DonacionSegmentadaResponse> donacionSegmentadaResponse = donacionesSegmentadasService.obtenerDonacionesSegmentadasEntregadasRecientes();
    return ResponseEntity.ok(donacionSegmentadaResponse);
  }
}
