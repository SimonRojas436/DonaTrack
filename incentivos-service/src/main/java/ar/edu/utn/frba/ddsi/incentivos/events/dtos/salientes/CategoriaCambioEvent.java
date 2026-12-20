package ar.edu.utn.frba.ddsi.incentivos.events.dtos.salientes;

public record CategoriaCambioEvent(
    String donanteId,
    String nuevaCategoriaId,
    String nombreCategoria
) {}
