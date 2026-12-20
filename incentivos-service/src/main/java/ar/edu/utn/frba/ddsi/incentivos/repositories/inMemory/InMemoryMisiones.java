package ar.edu.utn.frba.ddsi.incentivos.repositories.inMemory;

import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import ar.edu.utn.frba.ddsi.incentivos.repositories.MisionesRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//@Service
public class InMemoryMisiones implements MisionesRepository {
  private final List<Mision> misiones = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Mision save(Mision mision) {
    if (mision.getId() == null) {
      // mision.setId(UUID.randomUUID().toString());
      misiones.add(mision);
      return mision;
    }
    misiones.removeIf(d -> d.getId().equals(mision.getId()));
    misiones.add(mision);
    return mision;
  }

  @Override
  public Optional<Mision> findById(String id) {
    return misiones.stream()
        .filter(mision -> mision.getId().equals(id) && !mision.isEliminado())
        .findFirst();
  }

  @Override
  public List<Mision> findAll() {
    return misiones.stream()
        .filter(n -> !n.isEliminado())
        .collect(Collectors.toList());
  }

  @Override
  public List<Mision> findAllById(List<String> ids) {
    if (ids == null || ids.isEmpty()) {
      return Collections.emptyList();
    }
    return misiones.stream()
        .filter(m -> ids.contains(m.getId()) && !m.isEliminado())
        .collect(Collectors.toList());
  }

  @Override
  public void deleteById(String id) {
    misiones.stream()
        .filter(m -> m.getId().equals(id))
        .findFirst()
        .ifPresent(Mision::eliminar);
  }
}
