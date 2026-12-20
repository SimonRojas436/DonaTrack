package ar.edu.utn.frba.ddsi.donaciones.controllers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.importaciones.ImportacionResponse;
import ar.edu.utn.frba.ddsi.donaciones.services.ImportacionesService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/servicio-donaciones/importaciones")
public class ImportacionesController {
  private final ImportacionesService importacionesService;

  public ImportacionesController(
      ImportacionesService importacionesService
  ) {
    this.importacionesService = importacionesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<ImportacionResponse> subirArchivo(@RequestParam("archivo") MultipartFile archivo) {
    ImportacionResponse importacionResponse = importacionesService.subirArchivo(archivo);
    return ResponseEntity.status(HttpStatus.CREATED).body(importacionResponse);
  }

  @PostMapping("/{id}/procesar-pendiente")
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<Void> procesarPendientes(@PathVariable String id) {
    importacionesService.procesarArchivo(id);
    return ResponseEntity.ok().build();
  }

  @GetMapping
  @PreAuthorize("hasRole('ADMINISTRADOR')")
  public ResponseEntity<List<ImportacionResponse>> obtenerImportaciones() {
    List<ImportacionResponse> importaciones = importacionesService.obtenerImportacionesRecientes();
    return ResponseEntity.ok(importaciones);
  }
}
