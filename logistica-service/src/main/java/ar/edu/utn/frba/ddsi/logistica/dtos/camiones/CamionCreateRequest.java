package ar.edu.utn.frba.ddsi.logistica.dtos.camiones;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CamionCreateRequest(

    @NotBlank(message = "La patente es obligatoria")
    String patente,

    @NotNull(message = "La capacidad de carga es obligatoria")
    @Positive(message = "La capacidad de carga debe ser mayor a cero")
    Double capacidadCargaKg,

    @NotNull(message = "La capacidad de volumen es obligatoria")
    @Positive(message = "La capacidad de volumen debe ser mayor a cero")
    Double capacidadVolumenM3,

    @NotNull(message = "La altura es obligatoria")
    @Positive(message = "La altura debe ser mayor a cero")
    Double alturaM
) {}
