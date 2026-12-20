package ar.edu.utn.frba.ddsi.donaciones.adapters;

import java.io.InputStream;

public interface FileStorageAdapter {

  void subirArchivo(String path, InputStream inputStream, long contentLength, String contentType);

  InputStream descargarArchivo(String path);
}