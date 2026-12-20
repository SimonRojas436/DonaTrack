package ar.edu.utn.frba.ddsi.donaciones.services.Impl;

import ar.edu.utn.frba.ddsi.donaciones.adapters.FileStorageAdapter;
import ar.edu.utn.frba.ddsi.donaciones.dtos.archivos.ArchivoSubidoResponse;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.IntegrationException;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.donaciones.services.ArchivosService;
import java.io.InputStream;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ArchivosServiceImpl implements ArchivosService {
  private final FileStorageAdapter fileStorageAdapter;
  private final String publicUrl;

  public ArchivosServiceImpl(
      FileStorageAdapter fileStorageAdapter,
      @Value("${storage.public-url}") String publicUrl
  ) {
    this.fileStorageAdapter = fileStorageAdapter;
    this.publicUrl = publicUrl;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public ArchivoSubidoResponse subirImagen(MultipartFile archivo, String tipo) {
    if (archivo == null || archivo.isEmpty()) { throw new IllegalArgumentException("El archivo seleccionado está vacío."); }
    String contentType = archivo.getContentType() != null ? archivo.getContentType() : "image/jpeg";
    String extension = getExtension(archivo.getOriginalFilename());
    String folder = "comprobantes".equalsIgnoreCase(tipo) ? "comprobantes/" : "bienes/";
    String nombreGenerado = UUID.randomUUID() + (extension.isEmpty() ? "" : "." + extension);
    String path = folder + nombreGenerado;
    try {
      fileStorageAdapter.subirArchivo(path, archivo.getInputStream(), archivo.getSize(), contentType);
      String urlPublica = publicUrl + "/archivos/ver/" + ("comprobantes".equalsIgnoreCase(tipo) ? "comprobantes/" : "bienes/") + nombreGenerado;
      return new ArchivoSubidoResponse(urlPublica, archivo.getOriginalFilename(), contentType, archivo.getSize());
    } catch (Exception e) {
      throw new IntegrationException("Error al subir la imagen a la nube: " + e.getMessage());
    }
  }

  @Override
  public byte[] obtenerImagen(String tipo, String nombreArchivo) {
    String folder = "comprobantes".equalsIgnoreCase(tipo) ? "comprobantes/" : "bienes/";
    String path = folder + nombreArchivo;
    try (InputStream inputStream = fileStorageAdapter.descargarArchivo(path)) {
      return inputStream.readAllBytes();
    } catch (Exception e) {
      throw new ResourceNotFoundException("No se encontró la imagen solicitada: " + nombreArchivo);
    }
  }

  private String getExtension(String originalFilename) {
    if (originalFilename != null && originalFilename.contains(".")) {
      return originalFilename.substring(originalFilename.lastIndexOf(".") + 1);
    }
    return "";
  }
}
