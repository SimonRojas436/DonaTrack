package ar.edu.utn.frba.ddsi.donaciones.services;

import ar.edu.utn.frba.ddsi.donaciones.dtos.archivos.ArchivoSubidoResponse;
import org.springframework.web.multipart.MultipartFile;

public interface ArchivosService {

  ArchivoSubidoResponse subirImagen(MultipartFile archivo, String tipo);

  byte[] obtenerImagen(String tipo, String nombreArchivo);
}
