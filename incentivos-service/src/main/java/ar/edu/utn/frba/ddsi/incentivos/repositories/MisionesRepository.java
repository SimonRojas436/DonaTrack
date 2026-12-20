package ar.edu.utn.frba.ddsi.incentivos.repositories;

import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import java.util.List;
import java.util.Optional;

public interface MisionesRepository {

  Mision save(Mision mision);

  Optional<Mision> findById(String id);

  List<Mision> findAll();

  List<Mision> findAllById(List<String> ids);

  void deleteById(String id);
}
