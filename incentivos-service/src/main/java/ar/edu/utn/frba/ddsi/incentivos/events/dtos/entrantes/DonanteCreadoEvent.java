package ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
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
