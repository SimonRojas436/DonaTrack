package ar.edu.utn.frba.ddsi.logistica.dtos.entregas;

import jakarta.validation.constraints.NotBlank;

public record EntregaFallidaRequest(
    @NotBlank(message = "El motivo del fallo es obligatorio")
    String motivo
) {}
