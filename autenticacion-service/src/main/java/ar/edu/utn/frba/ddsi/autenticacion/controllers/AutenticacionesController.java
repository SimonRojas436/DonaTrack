package ar.edu.utn.frba.ddsi.autenticacion.controllers;

import ar.edu.utn.frba.ddsi.autenticacion.dtos.AutenticacionResponse;
import ar.edu.utn.frba.ddsi.autenticacion.dtos.ChangePasswordRequest;
import ar.edu.utn.frba.ddsi.autenticacion.dtos.LoginRequest;
import ar.edu.utn.frba.ddsi.autenticacion.dtos.RefreshTokenRequest;
import ar.edu.utn.frba.ddsi.autenticacion.dtos.RegisterRequest;
import ar.edu.utn.frba.ddsi.autenticacion.services.AutenticacionesService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicio-autenticacion/autenticaciones")
public class AutenticacionesController {
  private final AutenticacionesService autenticacionesService;

  public AutenticacionesController(
      AutenticacionesService autenticacionesService
  ) {
    this.autenticacionesService = autenticacionesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @PostMapping("/register")
  public ResponseEntity<AutenticacionResponse> registrar(
      @Valid @RequestBody RegisterRequest req
  ) {
    AutenticacionResponse autenticacionResponse = autenticacionesService.register(req);
    return ResponseEntity.status(HttpStatus.CREATED).body(autenticacionResponse);
  }

  @PostMapping("/login")
  public ResponseEntity<AutenticacionResponse> login(
      @Valid @RequestBody LoginRequest req
  ) {
    AutenticacionResponse autenticacionResponse = autenticacionesService.login(req);
    return ResponseEntity.ok(autenticacionResponse);
  }

  @PostMapping("/refresh-token")
  public ResponseEntity<AutenticacionResponse> refresh(
      @Valid @RequestBody RefreshTokenRequest req
  ) {
    AutenticacionResponse autenticacionResponse = autenticacionesService.refreshToken(req);
    return ResponseEntity.ok(autenticacionResponse);
  }

  @PostMapping("/logout")
  public ResponseEntity<Void> logout(
      @Valid @RequestBody RefreshTokenRequest req
  ) {
    autenticacionesService.logout(req);
    return ResponseEntity.ok().build();
  }

  @PostMapping("/change-password")
  public ResponseEntity<Void> changePassword(
      @Valid @RequestBody ChangePasswordRequest req
  ) {
    autenticacionesService.changePassword(req);
    return ResponseEntity.ok().build();
  }
}
