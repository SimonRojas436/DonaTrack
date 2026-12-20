package ar.edu.utn.frba.ddsi.frontend.adapters.autenticacionServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.autenticacionServiceAdapters.AutenticacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.AutenticacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.ChangePasswordDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.LoginDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.RefreshTokenDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.RegisterDTO;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockAutenticaciones implements AutenticacionesAdapter {

  private final Key key;

  public MockAutenticaciones(@Value("${jwt.secret}") String secret) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
  }

  @Override
  public AutenticacionDTO login(LoginDTO request) {
    if (!"1234".equals(request.password())) {
      throw new RuntimeException("Credenciales inválidas en mock");
    }

    String rolMock = "DONANTE";
    String userId = "d1";

    if (request.email().contains("admin")) {
      rolMock = "ADMINISTRADOR";
      userId = "a1";
    } else if (request.email().contains("beneficiario")) {
      rolMock = "BENEFICIARIO";
      userId = "b1";
    }

    String mockToken = Jwts.builder()
        .setSubject(userId)
        .claim("rol", rolMock)
        .signWith(key)
        .compact();

    return new AutenticacionDTO(mockToken, "refresh-token-falso");
  }

  @Override
  public AutenticacionDTO register(RegisterDTO request) {
    String userId = UUID.randomUUID().toString();
    String rolMock = request.rol().name();

    String mockToken = Jwts.builder()
        .setSubject(userId)
        .claim("rol", rolMock)
        .signWith(key)
        .compact();

    return new AutenticacionDTO(mockToken, "refresh-token-falso");
  }

  @Override
  public void logout(RefreshTokenDTO dto) {
    // En mock no hace nada, solo simula el logout
  }

  @Override
  public void changePassword(ChangePasswordDTO dto) {
    // En mock no hace nada, solo simula el cambio de contraseña
  }
}
