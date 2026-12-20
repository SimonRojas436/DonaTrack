package ar.edu.utn.frba.ddsi.donaciones.controllers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.catalogos.CatalogoResponse;
import ar.edu.utn.frba.ddsi.donaciones.services.CatalogosService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-donaciones/catalogos")
public class CatalogosController {
  private final CatalogosService catalogosService;

  public CatalogosController(
      CatalogosService catalogosService
  ) {
    this.catalogosService = catalogosService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping("/estados-donacion")
  public ResponseEntity<List<CatalogoResponse>> obtenerEstadosDonacion() {
    List<CatalogoResponse> catalogoResponse = catalogosService.obtenerEstadosDonacion();
    return ResponseEntity.ok(catalogoResponse);
  }

  @GetMapping("/estados-bien")
  public ResponseEntity<List<CatalogoResponse>> obtenerEstadosBien() {
    List<CatalogoResponse> catalogoResponse = catalogosService.obtenerEstadosBien();
    return ResponseEntity.ok(catalogoResponse);
  }

  @GetMapping("/unidades-medida")
  public ResponseEntity<List<CatalogoResponse>> obtenerUnidadesMedida() {
    List<CatalogoResponse> catalogoResponse = catalogosService.obtenerUnidadesMedida();
    return ResponseEntity.ok(catalogoResponse);
  }
  @GetMapping("/tipos-documento")
  public ResponseEntity<List<CatalogoResponse>> obtenerTiposDocumento() {
    List<CatalogoResponse> catalogoResponse = catalogosService.obtenerTiposDocumento();
    return ResponseEntity.ok(catalogoResponse);
  }

  @GetMapping("/generos")
  public ResponseEntity<List<CatalogoResponse>> obtenerGeneros() {
    List<CatalogoResponse> catalogoResponse = catalogosService.obtenerGeneros();
    return ResponseEntity.ok(catalogoResponse);
  }

  @GetMapping("/tipos-juridicos")
  public ResponseEntity<List<CatalogoResponse>> obtenerTiposJuridicos() {
    List<CatalogoResponse> catalogoResponse = catalogosService.obtenerTiposJuridicos();
    return ResponseEntity.ok(catalogoResponse);
  }
}
