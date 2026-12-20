package ar.edu.utn.frba.ddsi.incentivos.dtos.errors;

import java.time.Instant;

public record ErrorResponse(
    String error,
    String message,
    Instant timestamp
) {}
