package ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes;

import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoPersona;
import java.util.List;

public record DonanteCreadoEvent(
    String donanteId,
    String usuarioId,
    TipoPersona tipoPersona,
    String nombre,
    String email,
    String telefono,
    String medioContactoPredeterminado,
    List<String> correosRepresentantes
) {}
