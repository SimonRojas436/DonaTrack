package ar.edu.utn.frba.ddsi.frontend.dtos.necesidades;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NecesidadCreateDTO(
    @NotNull(message = "El ID del usuario es obligatorio")
    String usuarioId,

    @NotBlank(message = "La descripción de la donación es obligatoria")
    String descripcion,

    @NotNull(message = "El ID del subcategoria es obligatoria")
    String subcategoriaId,

    @Min(value = 1, message = "La cantidad requerida debe ser como mínimo 1")
    Integer cantidadRequerida,

    Integer periodo,

    @NotNull(message = "El tipo de la necesidad es obligatorio")
    String tipo
) {}
