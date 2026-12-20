package ar.edu.utn.frba.ddsi.autenticacion.repositories;

import ar.edu.utn.frba.ddsi.autenticacion.entities.RefreshToken;
import ar.edu.utn.frba.ddsi.autenticacion.entities.Usuario;
import java.util.List;
import java.util.Optional;

public interface RefreshTokensRepository {

  RefreshToken save(RefreshToken refreshToken);

  Optional<RefreshToken> findById(String id);

  Optional<RefreshToken> findByToken(String token);

  List<RefreshToken> findByUsuario(Usuario usuario);

  List<RefreshToken> findValidTokensByUsuario(Usuario usuario);

  void delete(RefreshToken refreshToken);

  void deleteExpiredTokens();
}
