package ar.edu.utn.frba.ddsi.donaciones.repositories.inMemory;

import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoDocumento;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonantesRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@Service
public class InMemoryDonantes implements DonantesRepository {
  private final List<Donante> donantes = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Donante save(Donante donante) {
    if (donante.getId() == null) {
      //donante.setId(UUID.randomUUID().toString());
      donantes.add(donante);
      return donante;
    }
    donantes.add(donante);
    return donante;
  }

  @Override
  public void saveAll(List<Donante> donantes) {
    donantes.forEach(this::save);
  }

  @Override
  public Optional<Donante> findById(String id) {
    return donantes.stream()
        .filter(donante -> donante.getId().equals(id))
        .findFirst();
  }

  @Override
  public Optional<Donante> findByUsuarioId(String usuarioId) {
    return Optional.empty();
  }

  @Override
  public List<Donante> findAll() {
    return this.donantes;
  }

  @Override
  public Optional<Donante> findByEmail(String email) {
    return donantes.stream()
        .filter(d -> d.getEmail() != null && d.getEmail().equalsIgnoreCase(email))
        .findFirst();
  }

  @Override
  public List<Donante> findByFechaUltimaInteraccionBefore(LocalDate fechaLimite) {
    return donantes.stream()
        .filter(d -> d.getFechaUltimaInteraccion().isBefore(fechaLimite))
        .toList();
  }
}
