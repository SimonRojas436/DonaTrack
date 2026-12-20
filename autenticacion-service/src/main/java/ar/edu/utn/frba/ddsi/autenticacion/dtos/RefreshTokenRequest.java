package ar.edu.utn.frba.ddsi.autenticacion.dtos;

import jakarta.validation.constraints.NotBlank;

public record RefreshTokenRequest(

    @NotBlank(message = "El refresh token es obligatorio")
    String refreshToken
) {}
