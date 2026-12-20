package ar.edu.utn.frba.ddsi.autenticacion.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.autenticacion.entities.RefreshToken;
import ar.edu.utn.frba.ddsi.autenticacion.entities.Usuario;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JPARefreshTokensRepository extends JpaRepository<RefreshToken, String> {

  Optional<RefreshToken> findByToken(String token);

  List<RefreshToken> findByUsuario(Usuario usuario);

  @Query("SELECT rt FROM RefreshToken rt WHERE rt.usuario = :usuario AND rt.revoked = false AND rt.expiryDate > :now")
  List<RefreshToken> findValidTokensByUsuario(@Param("usuario") Usuario usuario, @Param("now") LocalDateTime now);

  @Query("DELETE FROM RefreshToken rt WHERE rt.expiryDate < :now")
  void deleteExpiredTokens(@Param("now") LocalDateTime now);
}
