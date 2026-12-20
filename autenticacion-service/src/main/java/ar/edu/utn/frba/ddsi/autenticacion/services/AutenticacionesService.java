package ar.edu.utn.frba.ddsi.autenticacion.services;

import ar.edu.utn.frba.ddsi.autenticacion.dtos.AutenticacionResponse;
import ar.edu.utn.frba.ddsi.autenticacion.dtos.ChangePasswordRequest;
import ar.edu.utn.frba.ddsi.autenticacion.dtos.LoginRequest;
import ar.edu.utn.frba.ddsi.autenticacion.dtos.RefreshTokenRequest;
import ar.edu.utn.frba.ddsi.autenticacion.dtos.RegisterRequest;
import ar.edu.utn.frba.ddsi.autenticacion.events.dtos.entrantes.DonanteImportadoEvent;

public interface AutenticacionesService {

  AutenticacionResponse register(RegisterRequest req);

  AutenticacionResponse login(LoginRequest req);

  AutenticacionResponse refreshToken(RefreshTokenRequest req);

  void logout(RefreshTokenRequest req);

  void changePassword(ChangePasswordRequest req);

  void generarCredencialesAcceso(DonanteImportadoEvent event);
}