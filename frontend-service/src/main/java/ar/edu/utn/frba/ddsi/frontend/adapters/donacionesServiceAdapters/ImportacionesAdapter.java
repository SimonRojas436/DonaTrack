package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.importaciones.ImportacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.importaciones.ImportacionPageDTO;
import org.springframework.web.multipart.MultipartFile;

public interface ImportacionesAdapter {

  ImportacionDTO subirArchivo(MultipartFile archivo);

  void procesarPendiente(String id);

  ImportacionPageDTO obtenerImportaciones(int page, int size);
}
