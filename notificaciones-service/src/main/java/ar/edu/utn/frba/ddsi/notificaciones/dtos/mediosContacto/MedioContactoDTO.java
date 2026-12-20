package ar.edu.utn.frba.ddsi.notificaciones.dtos.mediosContacto;

import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.TipoContacto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MedioContactoDTO(

    @NotBlank(message = "El valor del medio de contacto no puede estar vacío.")
    String valor,

    @NotNull(message = "El tipo de medio de contacto es obligatorio.")
    TipoContacto tipo
) {}
