package ar.edu.utn.frba.ddsi.autenticacion.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.autenticacion.entities.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPAUsuariosRepository extends JpaRepository<Usuario, String> {

  Optional<Usuario> findByEmail(String email);
}
