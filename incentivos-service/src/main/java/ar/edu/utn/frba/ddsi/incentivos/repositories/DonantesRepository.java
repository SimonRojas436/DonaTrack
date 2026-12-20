package ar.edu.utn.frba.ddsi.incentivos.repositories;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import java.util.List;
import java.util.Optional;

public interface DonantesRepository {
  Donante save(Donante donante);

  Optional<Donante> findById(String id);

  Optional<Donante> findByUsuarioId(String usuarioId);

  List<Donante> findAll();

  void deleteById(String id);
}
