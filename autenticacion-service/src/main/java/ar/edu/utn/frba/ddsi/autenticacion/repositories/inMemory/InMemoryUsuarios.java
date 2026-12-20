package ar.edu.utn.frba.ddsi.autenticacion.repositories.inMemory;

import ar.edu.utn.frba.ddsi.autenticacion.entities.Usuario;
import ar.edu.utn.frba.ddsi.autenticacion.repositories.UsuariosRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

// @Repository
public class InMemoryUsuarios implements UsuariosRepository {
  private final List<Usuario> usuarios = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Usuario save(Usuario usuario) {
    if (usuario.getId() == null || usuario.getId().isBlank()) {
      usuario.setId(UUID.randomUUID().toString());
    } else {
      // Si ya existía, lo quitamos para actualizarlo con el nuevo estado
      usuarios.removeIf(u -> u.getId().equals(usuario.getId()));
    }
    usuarios.add(usuario);
    return usuario;
  }

  @Override
  public Optional<Usuario> findUsuarioById(String usuarioId) {
    return usuarios.stream()
        .filter(u -> u.getId() != null && u.getId().equals(usuarioId))
        .findFirst();
  }

  @Override
  public Optional<Usuario> findByEmail(String email) {
    return usuarios.stream()
        .filter(u -> u.getEmail() != null && u.getEmail().equalsIgnoreCase(email))
        .findFirst();
  }
}
