package ar.edu.utn.frba.ddsi.frontend.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Componente utilitario encargado de procesar la criptografía de los JSON Web Tokens (JWT).
 *
 * Verifica la firma del token emitido por el autenticacion-service garantizando su integridad,
 * y expone sus claims (cuerpo) para extraer datos de sesión como el rol y el identificador
 * del usuario, evitando así llamadas HTTP redundantes al backend.
 */
@Component
public class JwtClaimsReader {
  public static final String CLAIM_ROL = "rol";
  public static final String CLAIM_PERMISOS = "permisos";
  private final Key key;

  public JwtClaimsReader(
      @Value("${jwt.secret}") String secret
  ) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public Claims obtenerClaims(String token) {
    return Jwts.parserBuilder()
        .setSigningKey(key)
        .build()
        .parseClaimsJws(token)
        .getBody();
  }
}
