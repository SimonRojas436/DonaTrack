package ar.edu.utn.frba.ddsi.donaciones.entities.importaciones.lectores;

import ar.edu.utn.frba.ddsi.donaciones.dtos.importaciones.DonanteImportCreateRequest;
import java.io.InputStream;
import java.util.List;

public interface EstrategiaLectura {

  boolean soporta(String nombreArchivo);

  List<DonanteImportCreateRequest> importarArchivo(InputStream inputStream);
}
