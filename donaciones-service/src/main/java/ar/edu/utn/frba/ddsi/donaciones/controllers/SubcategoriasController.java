package ar.edu.utn.frba.ddsi.donaciones.controllers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias.SubcategoriaCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias.SubcategoriaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias.SubcategoriaUpdateRequest;
import ar.edu.utn.frba.ddsi.donaciones.services.SubcategoriasService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-donaciones/subcategorias")
public class SubcategoriasController {
  private final SubcategoriasService subcategoriasService;

  public SubcategoriasController(
      SubcategoriasService subcategoriasService
  ) {
    this.subcategoriasService = subcategoriasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<SubcategoriaResponse> crearSubcategoria(
      @Valid @RequestBody SubcategoriaCreateRequest subcategoriaCreateRequest
  ) {
    SubcategoriaResponse subcategoriaResponse = subcategoriasService.crearSubcategoria(subcategoriaCreateRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(subcategoriaResponse);
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<SubcategoriaResponse> actualizarSubcategoria(
      @PathVariable String id,
      @Valid @RequestBody SubcategoriaUpdateRequest subcategoriaUpdateRequest
  ) {
    SubcategoriaResponse subcategoriaResponse = subcategoriasService.actualizarSubcategoria(id, subcategoriaUpdateRequest);
    return ResponseEntity.ok(subcategoriaResponse);
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('DONANTE', 'BENEFICIARIO', 'ADMINISTRADOR')")
  public ResponseEntity<SubcategoriaResponse> obtenerSubcategoriaPorId(@PathVariable String id) {
    SubcategoriaResponse subcategoriaResponse = subcategoriasService.obtenerSubcategoriaPorId(id);
    return ResponseEntity.ok(subcategoriaResponse);
  }

  @GetMapping
  @PreAuthorize("hasAnyRole('DONANTE', 'BENEFICIARIO', 'ADMINISTRADOR')")
  public ResponseEntity<List<SubcategoriaResponse>> obtenerSubcategorias() {
    List<SubcategoriaResponse> subcategorias = subcategoriasService.obtenerSubcategorias();
    return ResponseEntity.ok(subcategorias);
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> eliminarSubcategoriaPorId(@PathVariable String id) {
    subcategoriasService.eliminarSubcategoriaPorId(id);
    return ResponseEntity.noContent().build();
  }
}
