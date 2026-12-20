package ar.edu.utn.frba.ddsi.donaciones.controllers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioProfileResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioUpdateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.DonacionSegmentadaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import ar.edu.utn.frba.ddsi.donaciones.services.BeneficiariosService;
import jakarta.validation.Valid;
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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-donaciones/beneficiarios")
public class BeneficiariosController {
  private final BeneficiariosService beneficiariosService;

  public BeneficiariosController(
      BeneficiariosService beneficiariosService
  ) {
    this.beneficiariosService = beneficiariosService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasAnyRole('BENEFICIARIO', 'ADMINISTRADOR')")
  public ResponseEntity<BeneficiarioResponse> crearBeneficiario(
      Authentication authentication,
      @Valid @RequestBody BeneficiarioCreateRequest beneficiarioCreateRequest
  ) {
    String usuarioId = authentication.getName();
    BeneficiarioResponse beneficiarioResponse = beneficiariosService.crearBeneficiario(usuarioId, beneficiarioCreateRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(beneficiarioResponse);
  }

  @GetMapping("/{id}")
  public ResponseEntity<BeneficiarioResponse> obtenerBeneficiarioPorId(@PathVariable String id) {
    BeneficiarioResponse beneficiarioResponse = beneficiariosService.obtenerBeneficiarioPorId(id);
    return ResponseEntity.ok(beneficiarioResponse);
  }

  @GetMapping("/perfil")
  @PreAuthorize("hasRole('BENEFICIARIO')")
  public ResponseEntity<BeneficiarioProfileResponse> obtenerPerfilBeneficiario(Authentication authentication) {
    String usuarioId = authentication.getName();
    BeneficiarioProfileResponse response = beneficiariosService.obtenerBeneficiarioPorUsuarioId(usuarioId);
    return ResponseEntity.ok(response);
  }

  @GetMapping
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE', 'BENEFICIARIO')")
  public ResponseEntity<Page<BeneficiarioResponse>> obtenerBeneficiarios(
      @PageableDefault(page = 0, size = 12, sort = "razonSocial", direction = Sort.Direction.ASC) Pageable pageable
  ) {
    Page<BeneficiarioResponse> beneficiarioResponses = beneficiariosService.obtenerBeneficiarios(pageable);
    return ResponseEntity.ok(beneficiarioResponses);
  }

  @GetMapping("/mis-donaciones-asignadas")
  @PreAuthorize("hasRole('BENEFICIARIO')")
  public ResponseEntity<Page<DonacionSegmentadaResponse>> obtenerDonacionesAsignadasPorUsuarioId(
      Authentication authentication,
      @RequestParam(required = false) EstadoDonacion estado,
      @RequestParam(required = false) String categoriaId,
      @RequestParam(required = false) String subcategoriaId,
      @PageableDefault(page = 0, size = 2, sort = "fechaHoraCreacion", direction = Sort.Direction.DESC) Pageable pageable
  ) {
    String usuarioId = authentication.getName();
    Page<DonacionSegmentadaResponse> donaciones = beneficiariosService.obtenerDonacionesAsignadasPorUsuarioId(
        usuarioId, estado, categoriaId, subcategoriaId, pageable
    );
    return ResponseEntity.ok(donaciones);
  }

  @GetMapping("/mis-necesidades")
  @PreAuthorize("hasRole('BENEFICIARIO')")
  public ResponseEntity<Page<NecesidadResponse>> obtenerNecesidadesPorUsuarioId(
      Authentication authentication,
      @PageableDefault(page = 0, size = 10, sort = "fechaCreacion", direction = Sort.Direction.DESC) Pageable pageable
  ) {
    String usuarioId = authentication.getName();
    Page<NecesidadResponse> necesidades = beneficiariosService.obtenerNecesidadesPorUsuarioId(usuarioId, pageable);
    return ResponseEntity.ok(necesidades);
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<BeneficiarioResponse> actualizarBeneficiarioPorId(
      @PathVariable String id,
      @Valid @RequestBody BeneficiarioUpdateRequest beneficiarioUpdateRequest
  ) {
    BeneficiarioResponse beneficiarioResponse = beneficiariosService.actualizarBeneficiarioPorId(id, beneficiarioUpdateRequest);
    return ResponseEntity.ok(beneficiarioResponse);
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> eliminarBeneficiarioPorId(@PathVariable String id) {
    beneficiariosService.eliminarBeneficiarioPorId(id);
    return ResponseEntity.noContent().build();
  }
}
