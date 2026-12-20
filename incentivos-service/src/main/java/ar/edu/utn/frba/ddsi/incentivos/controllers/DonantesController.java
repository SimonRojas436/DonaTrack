package ar.edu.utn.frba.ddsi.incentivos.controllers;

import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.CategoriaDonanteResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.DonanteCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.DonanteResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.insignias.InsigniaResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.metricas.MetricasAcumuladasResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.metricas.MetricasMensualesResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.SecuenciaMisionesResponse;
import ar.edu.utn.frba.ddsi.incentivos.services.DonantesService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-incentivos/donantes")
public class DonantesController {
  private final DonantesService donantesService;

  public DonantesController(
      DonantesService donantesService
  ) {
    this.donantesService = donantesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<DonanteResponse> crearDonante(
      @Valid @RequestBody DonanteCreateRequest donanteRequest
  ) {
    DonanteResponse donanteResponse = donantesService.crearDonante(donanteRequest);
    return ResponseEntity.status(HttpStatus.OK).body(donanteResponse);
  }

  @GetMapping("/mis-metricas/actuales")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public ResponseEntity<MetricasMensualesResponse> obtenerMetricasActualesPorUsuarioId(
      Authentication authentication
  ) {
    String usuarioId = authentication.getName();
    MetricasMensualesResponse metricasMensualesResponses = donantesService.obtenerMetricasActualesPorUsuarioId(usuarioId);
    return ResponseEntity.status(HttpStatus.OK).body(metricasMensualesResponses);
  }

  @GetMapping("/mis-metricas/acumuladas")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public ResponseEntity<MetricasAcumuladasResponse> obtenerMetricasAcumuladasPorUsuarioId(
      Authentication authentication
  ) {
    String usuarioId = authentication.getName();
    MetricasAcumuladasResponse metricasAcumuladasResponse = donantesService.obtenerMetricasAcumuladasPorUsuarioId(usuarioId);
    return ResponseEntity.status(HttpStatus.OK).body(metricasAcumuladasResponse);
  }

  @GetMapping("/mis-misiones/completadas")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public ResponseEntity<List<MisionResponse>> obtenerMisionesCompletadasPorUsuarioId(
      Authentication authentication
  ) {
    String usuarioId = authentication.getName();
    List<MisionResponse> misionResponses = donantesService.obtenerMisionesCompletadasPorUsuarioId(usuarioId);
    return ResponseEntity.status(HttpStatus.OK).body(misionResponses);
  }

  @GetMapping("/mis-misiones/secuencia")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public ResponseEntity<SecuenciaMisionesResponse> obtenerSecuenciaMisionesPorUsuarioId(
      Authentication authentication
  ) {
    String usuarioId = authentication.getName();
    SecuenciaMisionesResponse secuenciaMisionesResponse = donantesService.obtenerSecuenciaMisionesPorUsuarioId(usuarioId);
    return ResponseEntity.status(HttpStatus.OK).body(secuenciaMisionesResponse);
  }

  @GetMapping("/mis-insignias")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public ResponseEntity<List<InsigniaResponse>> obtenerInsigniasPorUsuarioId(
      Authentication authentication
  ) {
    String usuarioId = authentication.getName();
    List<InsigniaResponse> insigniaResponses = donantesService.obtenerInsigniasObtenidasPorUsuarioId(usuarioId);
    return ResponseEntity.status(HttpStatus.OK).body(insigniaResponses);
  }

  @GetMapping("/mi-categoria")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public ResponseEntity<CategoriaDonanteResponse> obtenerCategoriaDonantePorUsuarioId(
      Authentication authentication
  ) {
    String usuarioId = authentication.getName();
    CategoriaDonanteResponse categoriaDonanteResponse = donantesService.obtenerCategoriaDonantePorUsuarioId(usuarioId);
    return ResponseEntity.status(HttpStatus.OK).body(categoriaDonanteResponse);
  }

  @GetMapping("/mis-metricas/historial")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public ResponseEntity<List<MetricasMensualesResponse>> obtenerHistorialMetricasPorUsuarioId(
      Authentication authentication
  ) {
    String usuarioId = authentication.getName();
    List<MetricasMensualesResponse> historial = donantesService.obtenerHistorialMetricasPorUsuarioId(usuarioId);
    return ResponseEntity.status(HttpStatus.OK).body(historial);
  }
}
