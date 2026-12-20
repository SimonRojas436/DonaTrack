package ar.edu.utn.frba.ddsi.autenticacion.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.autenticacion.entities.RefreshToken;
import ar.edu.utn.frba.ddsi.autenticacion.entities.Usuario;
import ar.edu.utn.frba.ddsi.autenticacion.repositories.RefreshTokensRepository;
import ar.edu.utn.frba.ddsi.autenticacion.repositories.inMySQL.JPA.JPARefreshTokensRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLRefreshTokens implements RefreshTokensRepository {
  private final JPARefreshTokensRepository jpaRepository;

  public InMySQLRefreshTokens(
      JPARefreshTokensRepository jpaRepository
  ) {
    this.jpaRepository = jpaRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public RefreshToken save(RefreshToken refreshToken) {
    return jpaRepository.save(refreshToken);
  }

  @Override
  public Optional<RefreshToken> findById(String id) {
    return jpaRepository.findById(id);
  }

  @Override
  public Optional<RefreshToken> findByToken(String token) {
    return jpaRepository.findByToken(token);
  }

  @Override
  public List<RefreshToken> findByUsuario(Usuario usuario) {
    return jpaRepository.findByUsuario(usuario);
  }

  @Override
  public List<RefreshToken> findValidTokensByUsuario(Usuario usuario) {
    return jpaRepository.findValidTokensByUsuario(usuario, LocalDateTime.now());
  }

  @Override
  public void delete(RefreshToken refreshToken) {
    jpaRepository.delete(refreshToken);
  }

  @Override
  public void deleteExpiredTokens() {
    jpaRepository.deleteExpiredTokens(LocalDateTime.now());
  }
}
