package ar.edu.utn.frba.ddsi.notificaciones.repository;

import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.Destinatario;
import java.util.List;
import java.util.Optional;

public interface DestinatarioRepository {

  Destinatario save(Destinatario destinatario);

  Optional<Destinatario> findById(String id);

  Optional<Destinatario> findByUsuarioId(String usuarioId);

  Optional<Destinatario> findByEmail(String email);

  List<Destinatario> findAll();
}
