package ar.edu.utn.frba.ddsi.donaciones.controllers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.categorias.CategoriaCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.categorias.CategoriaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.categorias.CategoriaUpdateRequest;
import ar.edu.utn.frba.ddsi.donaciones.services.CategoriasService;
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
@RequestMapping("/servicio-donaciones/categorias")
public class CategoriasController {
  private final CategoriasService categoriasService;

  public CategoriasController(
      CategoriasService categoriasService
  ) {
    this.categoriasService = categoriasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<CategoriaResponse> crearCategoria(
      @Valid @RequestBody CategoriaCreateRequest categoriaCreateRequest
  ) {
    CategoriaResponse categoriaResponse = categoriasService.crearCategoria(categoriaCreateRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(categoriaResponse);
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<CategoriaResponse> actualizarCategoria(
      @PathVariable String id,
      @Valid @RequestBody CategoriaUpdateRequest categoriaUpdateRequest
  ) {
    CategoriaResponse categoriaResponse = categoriasService.actualizarCategoria(id, categoriaUpdateRequest);
    return ResponseEntity.ok(categoriaResponse);
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('DONANTE', 'BENEFICIARIO', 'ADMINISTRADOR')")
  public ResponseEntity<CategoriaResponse> obtenerCategoriaPorId(@PathVariable String id) {
    CategoriaResponse categoriaResponse = categoriasService.obtenerCategoriaPorId(id);
    return ResponseEntity.ok(categoriaResponse);
  }

  @GetMapping
  @PreAuthorize("hasAnyRole('DONANTE', 'BENEFICIARIO', 'ADMINISTRADOR')")
  public ResponseEntity<List<CategoriaResponse>> obtenerCategorias() {
    List<CategoriaResponse> categoriaResponses = categoriasService.obtenerCategorias();
    return ResponseEntity.ok(categoriaResponses);
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> eliminarCategoriaPorId(@PathVariable String id) {
    categoriasService.eliminarCategoriaPorId(id);
    return ResponseEntity.noContent().build();
  }
}
