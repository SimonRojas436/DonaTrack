package ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EntregaFallidaEvent(
    String donacionId,
    String donanteId,
    String beneficiarioId,
    String motivo
) {}
