package ar.edu.utn.frba.ddsi.incentivos.repositories.inMemory;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.Donacion;
import ar.edu.utn.frba.ddsi.incentivos.repositories.DonacionesRepository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@Service
public class InMemoryDonaciones implements DonacionesRepository {
  private final List<Donacion> donaciones = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Donacion save(Donacion donacion) {
    if (donacion.getId() == null) {
      throw new IllegalArgumentException("La donacion debe tener un ID asignado obligatoriamente");
    }
    donaciones.removeIf(d -> d.getId().equals(donacion.getId()));
    donaciones.add(donacion);
    return donacion;
  }

  @Override
  public Optional<Donacion> findById(String id) {
    return donaciones.stream()
        .filter(d -> d.getId().equals(id))
        .findFirst();
  }

  @Override
  public List<Donacion> findAll() {
    return List.copyOf(this.donaciones);
  }

  @Override
  public List<Donacion> findByDonanteId(String id) {
    return donaciones.stream()
        .filter(d -> d.getDonante() != null && d.getDonante().getId().equals(id))
        .toList();
  }

  @Override
  public void deleteById(String id) {
    donaciones.removeIf(d -> d.getId().equals(id));
  }

}
