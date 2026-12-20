package ar.edu.utn.frba.ddsi.autenticacion.services.impl;

import ar.edu.utn.frba.ddsi.autenticacion.dtos.AutenticacionResponse;
import ar.edu.utn.frba.ddsi.autenticacion.dtos.ChangePasswordRequest;
import ar.edu.utn.frba.ddsi.autenticacion.dtos.LoginRequest;
import ar.edu.utn.frba.ddsi.autenticacion.dtos.RefreshTokenRequest;
import ar.edu.utn.frba.ddsi.autenticacion.dtos.RegisterRequest;
import ar.edu.utn.frba.ddsi.autenticacion.entities.RefreshToken;
import ar.edu.utn.frba.ddsi.autenticacion.entities.Rol;
import ar.edu.utn.frba.ddsi.autenticacion.entities.Usuario;
import ar.edu.utn.frba.ddsi.autenticacion.events.dtos.entrantes.DonanteImportadoEvent;
import ar.edu.utn.frba.ddsi.autenticacion.exceptions.EmailYaRegistradoException;
import ar.edu.utn.frba.ddsi.autenticacion.events.publishers.UsuarioEventPublisher;
import ar.edu.utn.frba.ddsi.autenticacion.repositories.RefreshTokensRepository;
import ar.edu.utn.frba.ddsi.autenticacion.repositories.UsuariosRepository;
import ar.edu.utn.frba.ddsi.autenticacion.services.AutenticacionesService;
import ar.edu.utn.frba.ddsi.autenticacion.providers.JwtTokenProvider;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AutenticacionesServiceImpl implements AutenticacionesService {
  private final UsuariosRepository usuariosRepository;
  private final UsuarioEventPublisher usuarioEventPublisher;
  private final PasswordEncoder passwordEncoder;
  private final JwtTokenProvider jwtTokenProvider;
  private final RefreshTokensRepository refreshTokensRepository;
  private final long refreshTokenExpirationMs;

  public AutenticacionesServiceImpl(
      UsuariosRepository usuariosRepository,
      UsuarioEventPublisher usuarioEventPublisher,
      PasswordEncoder passwordEncoder,
      JwtTokenProvider jwtTokenProvider,
      RefreshTokensRepository refreshTokensRepository,
      @Value("${jwt.refresh-token-expiration-ms:604800000}") long refreshTokenExpirationMs
  ) {
    this.usuariosRepository = usuariosRepository;
    this.usuarioEventPublisher = usuarioEventPublisher;
    this.passwordEncoder = passwordEncoder;
    this.jwtTokenProvider = jwtTokenProvider;
    this.refreshTokensRepository = refreshTokensRepository;
    this.refreshTokenExpirationMs = refreshTokenExpirationMs;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public AutenticacionResponse register(RegisterRequest req) {
    usuariosRepository.findByEmail(req.email() != null ? req.email().trim().toLowerCase() : "")
        .ifPresent(u -> { throw new EmailYaRegistradoException("El correo electrónico ya se encuentra registrado."); });
    String passwordHash = passwordEncoder.encode(req.password());
    Usuario usuario = new Usuario(req.email(), passwordHash, req.rol());
    Usuario usuarioGuardado = usuariosRepository.save(usuario);
    String accessToken = jwtTokenProvider.generarAccessToken(usuarioGuardado);
    String refreshToken = jwtTokenProvider.generarRefreshToken(usuarioGuardado);
    
    LocalDateTime expiryDate = LocalDateTime.now().plusDays(refreshTokenExpirationMs/86400000);
    RefreshToken refreshTokenEntity = new RefreshToken(refreshToken, usuarioGuardado, expiryDate);
    refreshTokensRepository.save(refreshTokenEntity);
    
    return new AutenticacionResponse(accessToken, refreshToken);
  }

  @Override
  @Transactional
  public AutenticacionResponse login(LoginRequest req) {
    Usuario usuario = usuariosRepository.findByEmail(req.email())
        .filter(u -> passwordEncoder.matches(req.password(), u.getPassword()))
        .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas"));

    String accessToken = jwtTokenProvider.generarAccessToken(usuario);
    String refreshToken = jwtTokenProvider.generarRefreshToken(usuario);
    
    LocalDateTime expiryDate = LocalDateTime.now().plusDays(refreshTokenExpirationMs / 86400000);
    RefreshToken refreshTokenEntity = new RefreshToken(refreshToken, usuario, expiryDate);
    refreshTokensRepository.save(refreshTokenEntity);

    return new AutenticacionResponse(accessToken, refreshToken);
  }

  @Override
  @Transactional
  public AutenticacionResponse refreshToken(RefreshTokenRequest req) {
    try {
      Claims claims = jwtTokenProvider.obtenerClaims(req.refreshToken());
      if (!jwtTokenProvider.esRefreshToken(claims)) {
        throw new BadCredentialsException("El token proporcionado no es un Refresh Token válido");
      }
      
      RefreshToken refreshTokenEntity = refreshTokensRepository.findByToken(req.refreshToken())
          .orElseThrow(() -> new BadCredentialsException("Refresh token no encontrado"));
      
      if (!refreshTokenEntity.isValid()) {
        throw new BadCredentialsException("Refresh token revocado o expirado");
      }
      
      String usuarioId = claims.getSubject();
      Usuario usuario = usuariosRepository.findUsuarioById(usuarioId)
          .orElseThrow(() -> new BadCredentialsException("No se encontró usuario con ID: " + usuarioId));
      
      refreshTokenEntity.revoke();
      refreshTokensRepository.save(refreshTokenEntity);
      
      String nuevoAccessToken = jwtTokenProvider.generarAccessToken(usuario);
      String nuevoRefreshToken = jwtTokenProvider.generarRefreshToken(usuario);
      
      LocalDateTime expiryDate = LocalDateTime.now().plusDays(refreshTokenExpirationMs/86400000);
      RefreshToken nuevoRefreshTokenEntity = new RefreshToken(nuevoRefreshToken, usuario, expiryDate);
      refreshTokensRepository.save(nuevoRefreshTokenEntity);
      
      return new AutenticacionResponse(nuevoAccessToken, nuevoRefreshToken);
    } catch (JwtException e) {
      throw new BadCredentialsException("Refresh token inválido o expirado");
    }
  }

  @Override
  @Transactional
  public void generarCredencialesAcceso(DonanteImportadoEvent event) {
    usuariosRepository.findByEmail(event.email() != null ? event.email().trim().toLowerCase() : "")
        .ifPresent(u -> { throw new EmailYaRegistradoException("El correo electrónico ya se encuentra registrado."); });
    String passwordTemporal = UUID.randomUUID().toString().substring(0, 8) + "A1!";
    String passwordHash = passwordEncoder.encode(passwordTemporal);
    Usuario usuario = new Usuario(event.email(), passwordHash, Rol.DONANTE);
    Usuario usuarioGuardado = usuariosRepository.save(usuario);
    usuarioEventPublisher.publicarCredencialesGeneradas(usuarioGuardado, event.donanteId(), event.nombre(), event.telefono(), passwordTemporal);
  }

  @Override
  @Transactional
  public void logout(RefreshTokenRequest req) {
    RefreshToken refreshTokenEntity = refreshTokensRepository.findByToken(req.refreshToken())
        .orElseThrow(() -> new BadCredentialsException("Refresh token no encontrado"));
    refreshTokenEntity.revoke();
    refreshTokensRepository.save(refreshTokenEntity);
  }

  @Override
  @Transactional
  public void changePassword(ChangePasswordRequest req) {
    Usuario usuario = usuariosRepository.findByEmail(req.email())
        .orElseThrow(() -> new BadCredentialsException("Usuario no encontrado"));

    if (!passwordEncoder.matches(req.oldPassword(), usuario.getPassword())) {
      throw new BadCredentialsException("La contraseña actual es incorrecta");
    }

    String newPasswordHash = passwordEncoder.encode(req.newPassword());
    usuario.setPassword(newPasswordHash);
    usuariosRepository.save(usuario);
  }
}
