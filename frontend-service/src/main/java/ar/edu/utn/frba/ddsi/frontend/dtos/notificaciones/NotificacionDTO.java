package ar.edu.utn.frba.ddsi.frontend.dtos.notificaciones;

public record NotificacionDTO(
    String id,
    String destinatarioId,
    String tipoContacto,
    String valorContacto,
    String asunto,
    String cuerpo,
    boolean completada,
    String motivoError,
    int intentos,
    String fechaEmision,
    String fechaEnvio
) {}
