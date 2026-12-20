package ar.edu.utn.frba.ddsi.donaciones.dtos.errors;

import java.time.Instant;

public record ErrorResponse(
    String error,
    String message,
    Instant timestamp
) {}
