package ar.edu.utn.frba.ddsi.notificaciones.filters;

import ar.edu.utn.frba.ddsi.notificaciones.utils.JwtClaimsReader;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
  private final JwtClaimsReader jwtClaimsReader;

  public JwtAuthenticationFilter(
      JwtClaimsReader jwtClaimsReader
  ) {
    this.jwtClaimsReader = jwtClaimsReader;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  protected void doFilterInternal(
      HttpServletRequest request,
      HttpServletResponse response,
      FilterChain filterChain
  ) throws ServletException, IOException {
    String header = request.getHeader("Authorization");

    if (header != null && header.startsWith("Bearer ")) {
      String token = header.substring(7);
      try {
        Claims claims = jwtClaimsReader.obtenerClaims(token);

        // Rechazar si envían un refresh token para consumir endpoints de negocio
        if (jwtClaimsReader.TYPE_REFRESH.equals(claims.get(jwtClaimsReader.CLAIM_TYPE))) {
          response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token inválido: Se requiere Access Token");
          return;
        }

        String usuarioId = claims.getSubject();
        List<GrantedAuthority> authorities = construirAuthorities(claims);

        var auth = new UsernamePasswordAuthenticationToken(usuarioId, null, authorities);
        SecurityContextHolder.getContext().setAuthentication(auth);
      } catch (Exception e) {
        response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token inválido o expirado");
        return;
      }
    }

    filterChain.doFilter(request, response);
  }

  private List<GrantedAuthority> construirAuthorities(Claims claims) {
    List<GrantedAuthority> authorities = new ArrayList<>();
    String rol = claims.get(JwtClaimsReader.CLAIM_ROL, String.class);
    if (rol != null && !rol.isBlank()) {
      // Si el claim ya viene como 'ROLE_ADMIN', no duplicamos el prefijo
      String roleName = rol.startsWith("ROLE_") ? rol : "ROLE_" + rol;
      authorities.add(new SimpleGrantedAuthority(roleName));
    }
    return authorities;
  }

  @Override
  protected boolean shouldNotFilter(HttpServletRequest request) {
    String path = request.getRequestURI();
    // Excluir endpoints públicos como consola H2, SWAGGER o Favicon
    return path.startsWith("/h2-console") || path.equals("/favicon.ico") || path.startsWith("/actuator");
  }
}
