package ar.edu.utn.frba.ddsi.incentivos.dtos.misiones;

import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.TipoMision;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MisionCreateRequest(

    @NotBlank(message = "El nombre de la misión es obligatorio")
    String nombre,

    @NotBlank(message = "La descripción de la misión es obligatoria")
    String descripcion,

    @Positive(message = "El objetivo de la misión debe ser mayor a cero")
    int objetivo,

    @NotNull(message = "El tipo de misión es obligatorio")
    TipoMision tipo,

    @NotNull(message = "El ID de la insignia de recompensa es obligatorio")
    String insigniaId,

    String siguienteMisionId
) {}
