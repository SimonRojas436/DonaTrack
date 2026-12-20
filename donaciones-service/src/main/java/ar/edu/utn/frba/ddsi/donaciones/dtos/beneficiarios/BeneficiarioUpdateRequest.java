package ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BeneficiarioUpdateRequest(

    @NotBlank(message = "La razón social es obligatoria")
    String razonSocial,

    @NotBlank(message = "La descripcion es obligatoria")
    String descripcion,

    @NotBlank(message = "La foto es obligatoria")
    String urlFoto,

    @NotBlank(message = "La dirección es obligatoria")
    String direccion,

    @NotNull(message = "La latitud es obligatoria")
    Double latitud,

    @NotNull(message = "La longitud es obligatoria")
    Double longitud
) {}
