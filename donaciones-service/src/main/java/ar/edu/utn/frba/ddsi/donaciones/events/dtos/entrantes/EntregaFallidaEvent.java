package ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes;

public record EntregaFallidaEvent(
    String donacionId,
    String donanteId,
    String beneficiarioId,
    String motivo
) {}
