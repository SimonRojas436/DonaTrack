package ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes;

import java.util.List;

public record DonanteCreadoEvent(
    String donanteId,
    String usuarioId,
    String tipoPersona,
    String nombre,
    String email,
    String telefono,
    String medioContactoPredeterminado,
    List<String> correosRepresentantes
) {}
