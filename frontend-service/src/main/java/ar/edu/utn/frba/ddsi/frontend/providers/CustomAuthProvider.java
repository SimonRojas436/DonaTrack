package ar.edu.utn.frba.ddsi.frontend.providers;

import ar.edu.utn.frba.ddsi.frontend.adapters.autenticacionServiceAdapters.AutenticacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.AutenticacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.LoginDTO;
import ar.edu.utn.frba.ddsi.frontend.utils.JwtClaimsReader;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 - Proveedor de autenticación personalizado que conecta el formulario de login del frontend
 - con el microservicio de autenticación (autenticacion-service).
 *
 - Se encarga de validar las credenciales vía HTTP, almacenar los tokens JWT devueltos
 - en la sesión web para futuras peticiones, y armar el contexto de seguridad en base a los roles.
 */
@Component
public class CustomAuthProvider implements AuthenticationProvider {
  private final AutenticacionesAdapter autenticacionesAdapter;
  private final JwtClaimsReader jwtClaimsReader;

  public CustomAuthProvider(
      AutenticacionesAdapter autenticacionesAdapter,
      JwtClaimsReader jwtClaimsReader
  ) {
    this.autenticacionesAdapter = autenticacionesAdapter;
    this.jwtClaimsReader = jwtClaimsReader;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Authentication authenticate(Authentication authentication) throws AuthenticationException {
    String email = authentication.getName();
    String password = authentication.getCredentials().toString();

    try {
      // 1. Armamos el request y delegamos al adaptador
      LoginDTO loginRequest = new LoginDTO(email, password);
      AutenticacionDTO autenticacionDTO = autenticacionesAdapter.login(loginRequest);

      // 2. Extraemos los valores del Record
      String accessToken = autenticacionDTO.accessToken();
      String refreshToken = autenticacionDTO.refreshToken();

      // 3. Guardamos en sesión
      ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
      HttpSession session = attributes.getRequest().getSession();
      session.setAttribute("accessToken", accessToken);
      session.setAttribute("refreshToken", refreshToken);
      session.setAttribute("email", email);

      // 4. Leer claims
      Claims claims = jwtClaimsReader.obtenerClaims(accessToken);
      String rol = claims.get(JwtClaimsReader.CLAIM_ROL, String.class);
      String userId = claims.getSubject();

      // 5. Armar roles
      List<GrantedAuthority> authorities = new ArrayList<>();
      if (rol != null) {
        authorities.add(new SimpleGrantedAuthority("ROLE_" + rol));
      }

      return new UsernamePasswordAuthenticationToken(userId != null ? userId : email, password, authorities);
    } catch (AuthenticationException e) {
      throw e;
    } catch (Exception e) {
      throw new BadCredentialsException("Usuario o contraseña incorrectos.");
    }
  }

  @Override
  public boolean supports(Class<?> authentication) {
    return authentication.equals(UsernamePasswordAuthenticationToken.class);
  }
}