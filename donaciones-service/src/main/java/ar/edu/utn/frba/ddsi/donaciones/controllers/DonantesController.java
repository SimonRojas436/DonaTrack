package ar.edu.utn.frba.ddsi.donaciones.controllers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.DonacionSegmentadaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteHumanoCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteJuridicoCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteProfileResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import ar.edu.utn.frba.ddsi.donaciones.services.DonantesService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-donaciones/donantes")
public class DonantesController {
  private final DonantesService donantesService;

  public DonantesController(
      DonantesService donantesService
  ) {
    this.donantesService = donantesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping("/humanos")
  @PreAuthorize("hasAnyRole('DONANTE', 'ADMINISTRADOR')")
  public ResponseEntity<DonanteResponse> crearDonanteHumano(
      Authentication authentication,
      @Valid @RequestBody DonanteHumanoCreateRequest donanteRequest
  ) {
    String usuarioId = authentication.getName();
    DonanteResponse response = donantesService.crearDonanteHumano(usuarioId, donanteRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @PostMapping("/juridicos")
  @PreAuthorize("hasAnyRole('DONANTE', 'ADMINISTRADOR')")
  public ResponseEntity<DonanteResponse> crearDonanteJuridico(
      Authentication authentication,
      @Valid @RequestBody DonanteJuridicoCreateRequest donanteRequest
  ) {
    String usuarioId = authentication.getName();
    DonanteResponse response = donantesService.crearDonanteJuridico(usuarioId, donanteRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<DonanteResponse> obtenerDonantePorId(@PathVariable String id) {
    DonanteResponse response = donantesService.obtenerDonantePorId(id);
    return ResponseEntity.ok(response);
  }

  @GetMapping("/email/{email}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<DonanteResponse> obtenerDonantePorEmail(@PathVariable String email) {
    DonanteResponse donanteResponse = donantesService.obtenerDonantePorEmail(email);
    return ResponseEntity.ok(donanteResponse);
  }

  @GetMapping("/perfil")
  @PreAuthorize("hasRole('DONANTE')")
  public ResponseEntity<DonanteProfileResponse> obtenerPerfilDonante(Authentication authentication) {
    String usuarioId = authentication.getName();
    DonanteProfileResponse response = donantesService.obtenerDonantePorUsuarioId(usuarioId);
    return ResponseEntity.ok(response);
  }

  @GetMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<List<DonanteResponse>> obtenerDonantes() {
    List<DonanteResponse> response = donantesService.obtenerDonantes();
    return ResponseEntity.ok(response);
  }

  @GetMapping("/mis-donaciones")
  @PreAuthorize("hasRole('DONANTE')")
  public ResponseEntity<Page<DonacionSegmentadaResponse>> obtenerDonacionesSegmentadasPorUsuarioId(
      Authentication authentication,
      @RequestParam(required = false) EstadoDonacion estado,
      @RequestParam(required = false) String categoriaId,
      @RequestParam(required = false) String subcategoriaId,
      @PageableDefault(page = 0, size = 2, sort = "fechaHoraCreacion", direction = Sort.Direction.DESC) Pageable pageable
  ) {
    String usuarioId = authentication.getName();
    Page<DonacionSegmentadaResponse> donaciones = donantesService.obtenerDonacionesSegmentadasPorUsuarioId(
        usuarioId, estado, categoriaId, subcategoriaId, pageable
    );
    return ResponseEntity.ok(donaciones);
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> eliminarDonantePorId(@PathVariable String id) {
    donantesService.eliminarDonantePorId(id);
    return ResponseEntity.noContent().build();
  }
}
