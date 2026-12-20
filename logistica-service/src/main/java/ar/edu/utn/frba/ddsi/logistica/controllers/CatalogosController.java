package ar.edu.utn.frba.ddsi.logistica.controllers;

import ar.edu.utn.frba.ddsi.logistica.dtos.catalogos.CatalogoResponse;
import ar.edu.utn.frba.ddsi.logistica.services.CatalogosService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-logistica/catalogos")
public class CatalogosController {
  private final CatalogosService catalogosService;

  public CatalogosController(
      CatalogosService catalogosService
  ) {
    this.catalogosService = catalogosService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping("/generos")
  public ResponseEntity<List<CatalogoResponse>> obtenerEstadosEntrega() {
    List<CatalogoResponse> catalogoResponse = catalogosService.obtenerEstadosEntrega();
    return ResponseEntity.ok(catalogoResponse);
  }

  @GetMapping("/tipos-documento")
  public ResponseEntity<List<CatalogoResponse>> obtenerEstadosPlanificacion() {
    List<CatalogoResponse> catalogoResponse = catalogosService.obtenerEstadosPlanificacion();
    return ResponseEntity.ok(catalogoResponse);
  }
}
