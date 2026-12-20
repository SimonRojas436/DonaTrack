package ar.edu.utn.frba.ddsi.incentivos.repositories;

import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Insignia;
import java.util.List;
import java.util.Optional;

public interface InsigniasRepository {

  Insignia save(Insignia insignia);

  Optional<Insignia> findById(String id);

  List<Insignia> findAll();

  void deleteById(String id);
}
