package ar.edu.utn.frba.ddsi.autenticacion.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.autenticacion.entities.Usuario;
import ar.edu.utn.frba.ddsi.autenticacion.repositories.UsuariosRepository;
import ar.edu.utn.frba.ddsi.autenticacion.repositories.inMySQL.JPA.JPAUsuariosRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLUsuarios implements UsuariosRepository {
  private final JPAUsuariosRepository jpaRepository;

  public InMySQLUsuarios(
      JPAUsuariosRepository jpaRepository
  ) {
    this.jpaRepository = jpaRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Usuario save(Usuario usuario) {
    return jpaRepository.save(usuario);
  }

  @Override
  public Optional<Usuario> findUsuarioById(String id) {
    return jpaRepository.findById(id);
  }

  @Override
  public Optional<Usuario> findByEmail(String email) {
    return jpaRepository.findByEmail(email);
  }
}