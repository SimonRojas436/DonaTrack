package ar.edu.utn.frba.ddsi.donaciones.dtos.bienes;

import ar.edu.utn.frba.ddsi.donaciones.entities.bienes.EstadoBien;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.UnidadMedida;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record BienCreateRequest(

    @NotBlank(message = "El nombre del bien es obligatoria")
    String nombre,

    @NotBlank(message = "La descripción del bien es obligatoria")
    String descripcion,

    @NotBlank(message = "La marca del bien es obligatoria")
    String marca,

    @Future(message = "La fecha de vencimiento debe ser una fecha futura")
    LocalDate fechaVencimiento,

    EstadoBien estado,

    @Min(value = 1, message = "La cantidad debe ser como mínimo 1")
    int cantidad,

    @NotNull(message = "El peso en kg es obligatorio")
    @Min(value = 0, message = "El peso no puede ser negativo")
    Double pesoKg,

    Double volumenM3,
    Double altoCm,
    Double anchoCm,
    Double largoCm,

    @NotNull(message = "La unidad de medida es obligatoria")
    UnidadMedida unidadMedida,

    String urlFoto,

    @NotNull(message = "El ID de la subcategoría es obligatorio")
    String subcategoriaId
) {
    public double calcularVolumenUnitarioM3() {
        if (volumenM3 != null && volumenM3 > 0) {
            return volumenM3;
        }
        if (altoCm != null && anchoCm != null && largoCm != null) {
            return (altoCm * anchoCm * largoCm) / 1_000_000.0;
        }
        return 0.0;
    }
}