package ar.edu.utn.frba.ddsi.donaciones.repositories.inMemory;

import ar.edu.utn.frba.ddsi.donaciones.entities.importaciones.Importacion;
import ar.edu.utn.frba.ddsi.donaciones.repositories.ImportacionesRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@Service
public class InMemoryImportaciones implements ImportacionesRepository {
  private final List<Importacion> importaciones = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Importacion save(Importacion importacion) {
    if (importacion.getId() == null) {
      //importacion.setId(UUID.randomUUID().toString());
      importaciones.add(importacion);
      return importacion;
    }
    // deleteById(importacion.getId());
    importaciones.add(importacion);
    return importacion;
  }

  @Override
  public Optional<Importacion> findById(String id) {
    return importaciones.stream()
        .filter(i -> i.getId().equals(id))
        .findFirst();
  }

  @Override
  public List<Importacion> findTop3ByOrderByFechaCreacionDesc() {
    return List.of();
  }
}
