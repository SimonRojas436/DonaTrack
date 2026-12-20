package ar.edu.utn.frba.ddsi.incentivos.repositories.inMemory;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.incentivos.repositories.DonantesRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//@Service
public class InMemoryDonantes implements DonantesRepository {
  private final List<Donante> donantes = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Donante save(Donante donante) {
    if (donante.getId() == null) {
      throw new IllegalArgumentException("El donante debe tener un ID asignado obligatoriamente");
    }
    donantes.removeIf(d -> d.getId().equals(donante.getId()));
    donantes.add(donante);
    return donante;
  }

  @Override
  public Optional<Donante> findById(String id) {
    return donantes.stream()
        .filter(donante -> donante.getId().equals(id) && !donante.isEliminado())
        .findFirst();
  }

  @Override
  public Optional<Donante> findByUsuarioId(String usuarioId) {
    return Optional.empty();
  }

  @Override
  public List<Donante> findAll() {
    return donantes.stream()
        .filter(n -> !n.isEliminado())
        .collect(Collectors.toList());
  }

  @Override
  public void deleteById(String id) {
    donantes.stream()
        .filter(d -> d.getId().equals(id))
        .findFirst()
        .ifPresent(Donante::eliminar);
  }
}
