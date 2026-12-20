package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.ImportacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.importaciones.ImportacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.importaciones.ImportacionPageDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ImportacionesService {
  private final ImportacionesAdapter importacionesAdapter;

  public ImportacionesService(
      ImportacionesAdapter importacionesAdapter
  ) {
    this.importacionesAdapter = importacionesAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public ImportacionDTO subirArchivo(MultipartFile archivo) {
    return importacionesAdapter.subirArchivo(archivo);
  }

  public void procesarPendiente(String id) {
    importacionesAdapter.procesarPendiente(id);
  }

  public ImportacionPageDTO obtenerImportaciones(int page, int size) {
    return importacionesAdapter.obtenerImportaciones(page, size);
  }
}
