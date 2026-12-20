package ar.edu.utn.frba.ddsi.notificaciones.repository.inMemory;

import ar.edu.utn.frba.ddsi.notificaciones.entities.notificaciones.Notificacion;
import ar.edu.utn.frba.ddsi.notificaciones.repository.NotificacionesRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

//@Service
public class InMemoryNotificaciones implements NotificacionesRepository {
  private final List<Notificacion> notificaciones = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Notificacion save(Notificacion notificacion) {
    if (notificacion.getId() == null) {
      notificacion.setId(UUID.randomUUID().toString());
      notificaciones.add(notificacion);
      return notificacion;
    }
    notificaciones.removeIf(d -> d.getId().equals(notificacion.getId()));
    notificaciones.add(notificacion);
    return notificacion;
  }

  @Override
  public Optional<Notificacion> findById(String id) {
    return Optional.empty();
  }

  @Override
  public Page<Notificacion> findByDestinatarioIdAndLeidaFalse(String destinatarioId, Pageable pageable) {
    return null;
  }
}
