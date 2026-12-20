package ar.edu.utn.frba.ddsi.donaciones.services;

import ar.edu.utn.frba.ddsi.donaciones.dtos.importaciones.ImportacionResponse;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public interface ImportacionesService {

  ImportacionResponse subirArchivo(MultipartFile archivo);

  void procesarArchivo(String id);

  List<ImportacionResponse> obtenerImportacionesRecientes();
}
