package ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes;

public record EntregaPreparadaEvent(
    String donacionId,
    String donanteId,
    String beneficiarioId,
    String camionPatente
) {}
