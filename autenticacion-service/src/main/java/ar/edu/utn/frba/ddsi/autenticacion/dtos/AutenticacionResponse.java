package ar.edu.utn.frba.ddsi.autenticacion.dtos;

public record AutenticacionResponse(
    String accessToken,
    String refreshToken
) {}
