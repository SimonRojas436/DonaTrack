package ar.edu.utn.frba.ddsi.incentivos.events.dtos.salientes;

public record MisionCumplidaEvent(
    String donanteId,
    String misionId,
    String nombreMision
) {}
