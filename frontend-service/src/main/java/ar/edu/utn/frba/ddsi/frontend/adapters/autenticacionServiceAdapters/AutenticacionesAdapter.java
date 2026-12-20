package ar.edu.utn.frba.ddsi.frontend.adapters.autenticacionServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.AutenticacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.ChangePasswordDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.LoginDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.RefreshTokenDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.RegisterDTO;

public interface AutenticacionesAdapter {

  AutenticacionDTO login(LoginDTO dto);

  AutenticacionDTO register(RegisterDTO dto);

  void logout(RefreshTokenDTO dto);

  void changePassword(ChangePasswordDTO dto);
}
