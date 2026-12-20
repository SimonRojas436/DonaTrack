package ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes;

public record EntregaPreparadaEvent(
    String donacionId,
    String donanteId,
    String beneficiarioId,
    String camionPatente
) {}
