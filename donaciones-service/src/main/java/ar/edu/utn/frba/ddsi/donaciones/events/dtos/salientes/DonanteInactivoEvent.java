package ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes;

public record DonanteInactivoEvent(
    String donanteId,
    String nombre
) {}
