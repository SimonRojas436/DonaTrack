package ar.edu.utn.frba.ddsi.notificaciones.dtos.notificaciones;

import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.TipoContacto;
import java.time.LocalDateTime;

public record NotificacionResponse(
    String id,
    String destinatarioId,
    TipoContacto tipoContacto,
    String valorContacto,
    String asunto,
    String cuerpo,
    boolean completada,
    String motivoError,
    int intentos,
    LocalDateTime fechaEmision,
    LocalDateTime fechaEnvio
) {}
