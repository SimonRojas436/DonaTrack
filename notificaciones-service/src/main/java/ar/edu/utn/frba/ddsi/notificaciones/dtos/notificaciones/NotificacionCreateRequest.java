package ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record NotificacionCreateRequest(

    @NotNull(message = "El ID del destinatario es obligatorio.")
    String destinatarioId,

    @NotBlank(message = "El asunto de la notificación es obligatorio.")
    @Size(max = 200, message = "El asunto no puede superar los 200 caracteres.")
    String asunto,

    @NotBlank(message = "El cuerpo del mensaje no puede estar vacío.")
    String cuerpo
) {}
