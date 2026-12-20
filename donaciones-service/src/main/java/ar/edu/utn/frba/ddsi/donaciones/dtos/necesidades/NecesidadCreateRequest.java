package ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.TipoNecesidad;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NecesidadCreateRequest(

    @NotNull(message = "El ID del usuario es obligatorio")
    String usuarioId,

    @NotBlank(message = "La descripción de la donación es obligatoria")
    String descripcion,

    @NotNull(message = "El ID del subcategoria es obligatoria")
    String subcategoriaId,

    @Min(value = 1, message = "La cantidad requerida debe ser como mínimo 1")
    int cantidadRequerida,

    int periodo,

    @NotNull(message = "El tipo de la necesidad es obligattorio")
    TipoNecesidad tipo
) {}