package ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record NecesidadUpdateRequest(

        @NotBlank(message = "La descripción de la donación es obligatoria")
        String descripcion,

        @NotNull(message = "El ID del subcategoria es obligatoria")
        String subcategoriaId,

        @Min(value = 1, message = "La cantidad requerida debe ser como mínimo 1")
        int cantidadRequerida,

        LocalDate fechaCreacion,

        int periodo
) {}