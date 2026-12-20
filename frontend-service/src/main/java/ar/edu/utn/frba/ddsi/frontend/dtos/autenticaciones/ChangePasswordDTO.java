package ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones;

public record ChangePasswordDTO(
    String email,
    String oldPassword,
    String newPassword
) {}
