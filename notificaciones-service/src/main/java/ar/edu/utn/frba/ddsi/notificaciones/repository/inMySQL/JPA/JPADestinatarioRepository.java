package ar.edu.utn.frba.ddsi.notificaciones.repository.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.Destinatario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPADestinatarioRepository extends JpaRepository<Destinatario, String> {

  Optional<Destinatario> findByIdAndEliminadoFalse(String id);

  Optional<Destinatario> findByUsuarioIdAndEliminadoFalse(String usuarioId);

  Optional<Destinatario> findByEmailAndEliminadoFalse(String email);

  List<Destinatario> findAllByEliminadoFalse();
}
