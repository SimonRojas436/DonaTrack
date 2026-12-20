package ar.edu.utn.frba.ddsi.donaciones.controllers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.archivos.ArchivoSubidoResponse;
import ar.edu.utn.frba.ddsi.donaciones.services.ArchivosService;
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
@RequestMapping("/servicio-donaciones/archivos")
public class ArchivosController {
  private final ArchivosService archivosService;

  public ArchivosController(
      ArchivosService archivosService
  ) {
    this.archivosService = archivosService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping(value = "/fotos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'BENEFICIARIO', 'DONANTE')")
  public ResponseEntity<ArchivoSubidoResponse> subirFoto(
      @RequestParam("foto") MultipartFile foto,
      @RequestParam(value = "tipo", defaultValue = "bienes") String tipo
  ) {
    ArchivoSubidoResponse archivoSubidoResponse = archivosService.subirImagen(foto, tipo);
    return ResponseEntity.status(HttpStatus.CREATED).body(archivoSubidoResponse);
  }

  @GetMapping("/ver/{tipo}/{nombreArchivo}")
  public ResponseEntity<byte[]> obtenerFoto(
      @PathVariable String tipo,
      @PathVariable String nombreArchivo
  ) {
    byte[] bytes = archivosService.obtenerImagen(tipo, nombreArchivo);
    MediaType mediaType = nombreArchivo.toLowerCase().endsWith(".png") ? MediaType.IMAGE_PNG : MediaType.IMAGE_JPEG;
    return ResponseEntity.ok().contentType(mediaType).body(bytes);
  }
}
