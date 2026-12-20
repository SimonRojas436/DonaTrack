package ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes;

import java.time.LocalDateTime;
import java.util.List;

public record EntregaExitosaEvent(
    String donacionId,
    String donanteId,
    String beneficiarioId,
    String camionPatente,
    List<String> urlFotos,
    LocalDateTime fechaHora
) {}
