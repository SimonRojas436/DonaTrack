package ar.edu.utn.frba.ddsi.incentivos.repositories;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.Donacion;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface DonacionesRepository {

  Donacion save(Donacion donacion);

  Optional<Donacion> findById(String id);

  List<Donacion> findAll();

  List<Donacion> findByDonanteId(String donanteId);

  void deleteById(String id);
}
