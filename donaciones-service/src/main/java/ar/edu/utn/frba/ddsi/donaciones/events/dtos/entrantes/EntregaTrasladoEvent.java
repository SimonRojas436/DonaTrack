package ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes;

public record EntregaTrasladoEvent(
    String donacionId,
    String donanteId,
    String beneficiarioId,
    String urlMapa
) {}
