package ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes;

public record CategoriaCambioEvent(
    String donanteId,
    String nuevaCategoriaId,
    String nombreCategoria
) {}
