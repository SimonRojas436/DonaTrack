package ar.edu.utn.frba.ddsi.autenticacion.repositories;

import ar.edu.utn.frba.ddsi.autenticacion.entities.Usuario;
import java.util.Optional;

public interface UsuariosRepository {

  Usuario save(Usuario usuario);

  Optional<Usuario> findUsuarioById(String id);

  Optional<Usuario> findByEmail(String email);
}
