package ar.edu.utn.frba.ddsi.gateway.filters;

import ar.edu.utn.frba.ddsi.gateway.utils.JwtClaimsReader;
import io.jsonwebtoken.Claims;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

public class JwtAuthenticationWebFilter implements WebFilter {
  private final JwtClaimsReader jwtClaimsReader;

  public JwtAuthenticationWebFilter(
      JwtClaimsReader jwtClaimsReader
  ) {
    this.jwtClaimsReader = jwtClaimsReader;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
    String path = exchange.getRequest().getURI().getPath();

    if (esRutaExcluida(path)) {
      return chain.filter(exchange);
    }

    String header = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

    if (header != null && header.startsWith("Bearer ")) {
      String token = header.substring(7);
      try {
        Claims claims = jwtClaimsReader.obtenerClaims(token);

        // Rechazar si envían un refresh token para consumir endpoints de negocio
        if (JwtClaimsReader.TYPE_REFRESH.equals(claims.get(JwtClaimsReader.CLAIM_TYPE))) {
          exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
          return exchange.getResponse().setComplete();
        }

        String usuarioId = claims.getSubject();
        List<GrantedAuthority> authorities = construirAuthorities(claims);
        var auth = new UsernamePasswordAuthenticationToken(usuarioId, null, authorities);

        return chain.filter(exchange)
            .contextWrite(ReactiveSecurityContextHolder.withAuthentication(auth));
      } catch (Exception e) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();
      }
    }

    return chain.filter(exchange);
  }

  private List<GrantedAuthority> construirAuthorities(Claims claims) {
    List<GrantedAuthority> authorities = new ArrayList<>();
    String rol = claims.get(JwtClaimsReader.CLAIM_ROL, String.class);
    if (rol != null && !rol.isBlank()) {
      String roleName = rol.startsWith("ROLE_") ? rol : "ROLE_" + rol;
      authorities.add(new SimpleGrantedAuthority(roleName));
    }
    return authorities;
  }

  private boolean esRutaExcluida(String path) {
    return path.startsWith("/actuator") || path.equals("/favicon.ico");
  }
}
