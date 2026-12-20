package ar.edu.utn.frba.ddsi.notificaciones.repository.inMemory;

import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.Destinatario;
import ar.edu.utn.frba.ddsi.notificaciones.repository.DestinatarioRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//@Service
public class InMemoryDestinatario implements DestinatarioRepository {
  private final List<Destinatario> destinatarios = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Destinatario save(Destinatario destinatario) {
    if (destinatario.getId() == null || destinatario.getId().isBlank()) {
      throw new IllegalArgumentException("No se puede guardar un destinatario sin su ID de origen.");
    }
    destinatarios.removeIf(d -> d.getId().equals(destinatario.getId()));
    destinatarios.add(destinatario);
    return destinatario;
  }

  @Override
  public Optional<Destinatario> findById(String id) {
    return destinatarios.stream()
        .filter(d -> d.getId().equals(id) && !d.isEliminado())
        .findFirst();
  }

  @Override
  public Optional<Destinatario> findByUsuarioId(String usuarioId) {
    return Optional.empty();
  }

  @Override
  public Optional<Destinatario> findByEmail(String email) {
    return Optional.empty();
  }

  @Override
  public List<Destinatario> findAll() {
    return this.destinatarios.stream()
        .filter(d -> !d.isEliminado())
        .collect(Collectors.toList());
  }
}
