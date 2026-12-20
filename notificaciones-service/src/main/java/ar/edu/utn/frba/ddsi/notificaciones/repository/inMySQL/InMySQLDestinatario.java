package ar.edu.utn.frba.ddsi.notificaciones.repository.inMySQL;

import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.Destinatario;
import ar.edu.utn.frba.ddsi.notificaciones.repository.DestinatarioRepository;
import ar.edu.utn.frba.ddsi.notificaciones.repository.inMySQL.JPA.JPADestinatarioRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLDestinatario implements DestinatarioRepository {
  private final JPADestinatarioRepository jpaRepository;

  public InMySQLDestinatario(
      JPADestinatarioRepository jpaRepository
  ) {
    this.jpaRepository = jpaRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Destinatario save(Destinatario destinatario) {
    return jpaRepository.save(destinatario);
  }

  @Override
  public Optional<Destinatario> findById(String id) {
    return jpaRepository.findByIdAndEliminadoFalse(id);
  }

  @Override
  public Optional<Destinatario> findByUsuarioId(String usuarioId) {
    return jpaRepository.findByUsuarioIdAndEliminadoFalse(usuarioId);
  }

  @Override
  public Optional<Destinatario> findByEmail(String email) {
    return jpaRepository.findByEmailAndEliminadoFalse(email);
  }

  @Override
  public List<Destinatario> findAll() {
    return jpaRepository.findAllByEliminadoFalse();
  }
}
