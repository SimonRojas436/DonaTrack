package ar.edu.utn.frba.ddsi.frontend.handlers;

import ar.edu.utn.frba.ddsi.frontend.adapters.autenticacionServiceAdapters.AutenticacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.RefreshTokenDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.stereotype.Component;

@Component
public class TokenRevocationLogoutHandler implements LogoutHandler {
  private final AutenticacionesAdapter autenticacionesAdapter;

  public TokenRevocationLogoutHandler(
      AutenticacionesAdapter autenticacionesAdapter
  ) {
    this.autenticacionesAdapter = autenticacionesAdapter;
  }

  @Override
  public void logout(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
    String refreshToken = (String) request.getSession().getAttribute("refreshToken");
    if (refreshToken != null) {
      try {
        autenticacionesAdapter.logout(new RefreshTokenDTO(refreshToken));
      } catch (Exception e) {
        // Log error but don't fail logout
        System.err.println("Error al revocar token: " + e.getMessage());
      }
    }
  }
}
