package ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones;

public record AutenticacionDTO(
    String accessToken,
    String refreshToken
) {}
