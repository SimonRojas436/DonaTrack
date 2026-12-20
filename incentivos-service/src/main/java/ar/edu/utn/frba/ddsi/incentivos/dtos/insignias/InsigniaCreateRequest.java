package ar.edu.utn.frba.ddsi.incentivos.dtos.insignias;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record InsigniaCreateRequest(

    @NotBlank(message = "El nombre de la insignia es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
    String nombre,

    @NotBlank(message = "La descripción de la insignia es obligatoria")
    String descripcion,

    @NotBlank(message = "La url de la foto de la insignia es obligatoria")
    String urlFoto
) {}
