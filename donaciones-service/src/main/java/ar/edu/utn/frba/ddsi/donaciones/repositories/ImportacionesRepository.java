package ar.edu.utn.frba.ddsi.donaciones.repositories;

import ar.edu.utn.frba.ddsi.donaciones.entities.importaciones.Importacion;
import java.util.List;
import java.util.Optional;

public interface ImportacionesRepository {

  Importacion save(Importacion entidadBeneficiaria);

  Optional<Importacion> findById(String id);

  List<Importacion> findTop3ByOrderByFechaCreacionDesc();
}
