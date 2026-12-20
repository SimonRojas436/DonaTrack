package ar.edu.utn.frba.ddsi.autenticacion.providers;

import ar.edu.utn.frba.ddsi.autenticacion.entities.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtTokenProvider {

  public static final String CLAIM_EMAIL = "email";
  public static final String CLAIM_ROL = "rol";
  public static final String CLAIM_PERMISOS = "permisos";
  public static final String CLAIM_TYPE = "type";
  public static final String TYPE_REFRESH = "refresh";

  private final Key key;
  private final long accessTokenExpirationMs;
  private final long refreshTokenExpirationMs;

  public JwtTokenProvider(
      @Value("${jwt.secret}") String secret,
      @Value("${jwt.access-token-expiration-ms:1800000}") long accessTokenExpirationMs, // 30 min
      @Value("${jwt.refresh-token-expiration-ms:604800000}") long refreshTokenExpirationMs // 7 días
  ) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    this.accessTokenExpirationMs = accessTokenExpirationMs;
    this.refreshTokenExpirationMs = refreshTokenExpirationMs;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public String generarAccessToken(Usuario usuario) {
    Date ahora = new Date();
    Date expiracion = new Date(ahora.getTime() + accessTokenExpirationMs);

    return Jwts.builder()
        .setSubject(usuario.getId())
        .setIssuer("autenticacion-service")
        .claim(CLAIM_EMAIL, usuario.getEmail())
        .claim(CLAIM_ROL, usuario.getRol().name())
        .claim(CLAIM_PERMISOS, List.of("ROLE_" + usuario.getRol().name()))
        .setIssuedAt(ahora)
        .setExpiration(expiracion)
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public String generarRefreshToken(Usuario usuario) {
    Date ahora = new Date();
    Date expiracion = new Date(ahora.getTime() + refreshTokenExpirationMs);

    return Jwts.builder()
        .setSubject(usuario.getId())
        .setIssuer("autenticacion-service")
        .claim(CLAIM_TYPE, TYPE_REFRESH)
        .setIssuedAt(ahora)
        .setExpiration(expiracion)
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public Claims obtenerClaims(String token) throws JwtException {
    return Jwts.parserBuilder()
        .setSigningKey(key)
        .build()
        .parseClaimsJws(token)
        .getBody();
  }

  public boolean esRefreshToken(Claims claims) {
    return TYPE_REFRESH.equals(claims.get(CLAIM_TYPE));
  }
}
