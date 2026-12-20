package ar.edu.utn.frba.ddsi.frontend.dtos.notificaciones;

import java.util.List;

public record NotificacionPageDTO(
    List<NotificacionDTO> content,
    int number,
    int size,
    long totalElements,
    int totalPages,
    boolean first,
    boolean last
) {}
