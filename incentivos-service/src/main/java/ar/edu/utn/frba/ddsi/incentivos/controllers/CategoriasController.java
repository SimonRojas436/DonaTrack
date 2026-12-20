package ar.edu.utn.frba.ddsi.incentivos.controllers;

import ar.edu.utn.frba.ddsi.incentivos.dtos.categorias.CategoriaCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.categorias.CategoriaResponse;
import ar.edu.utn.frba.ddsi.incentivos.services.CategoriasService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-incentivos/categorias")
public class CategoriasController {
  private final CategoriasService categoriasService;

  public CategoriasController(CategoriasService categoriasService) {
    this.categoriasService = categoriasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public CategoriaResponse crearCategoria(
      @Valid @RequestBody CategoriaCreateRequest categoriaCreateRequest
  ) {
    return categoriasService.crearCategoria(categoriaCreateRequest);
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public CategoriaResponse obtenerCategoriaPorId(@PathVariable String id) {
    return categoriasService.obtenerCategoriaPorId(id);
  }

  @GetMapping
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'DONANTE')")
  public List<CategoriaResponse> obtenerCategorias() {
    return categoriasService.obtenerCategorias();
  }
}
