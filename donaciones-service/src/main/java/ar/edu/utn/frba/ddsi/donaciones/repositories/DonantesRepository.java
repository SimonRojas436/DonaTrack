package ar.edu.utn.frba.ddsi.donaciones.repositories;

import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.Donante;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DonantesRepository {

  Donante save(Donante donante);

  void saveAll(List<Donante> donantes);

  Optional<Donante> findById(String id);

  Optional<Donante> findByUsuarioId(String usuarioId);

  List<Donante> findAll();

  Optional<Donante> findByEmail(String email);

  List<Donante> findByFechaUltimaInteraccionBefore(LocalDate fechaLimite);
}
