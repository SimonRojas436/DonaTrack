package ar.edu.utn.frba.ddsi.notificaciones.controllers;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.catalogos.CatalogoResponse;
import ar.edu.utn.frba.ddsi.notificaciones.services.CatalogosService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-notificaciones/catalogos")
public class CatalogosController {
  private final CatalogosService catalogosService;

  public CatalogosController(
      CatalogosService catalogosService
  ) {
    this.catalogosService = catalogosService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @GetMapping("/medios-contacto")
  public ResponseEntity<List<CatalogoResponse>> obtenerTiposContacto() {
    List<CatalogoResponse> catalogoResponse = catalogosService.obtenerTiposContacto();
    return ResponseEntity.ok(catalogoResponse);
  }
}
