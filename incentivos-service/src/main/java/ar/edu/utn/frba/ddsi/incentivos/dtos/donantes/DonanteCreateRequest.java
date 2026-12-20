package ar.edu.utn.frba.ddsi.incentivos.dtos.donantes;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DonanteCreateRequest(

    @NotNull(message = "El ID del donante es obligatorio")
    String id,

    String usuarioId,

    @NotBlank(message = "El nombre del donante es obligatorio")
    @Size(min = 2, message = "El nombre debe tener al menos 2 caracteres")
    String nombre
) {}