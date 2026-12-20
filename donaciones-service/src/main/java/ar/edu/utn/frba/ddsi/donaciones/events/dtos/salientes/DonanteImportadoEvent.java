package ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes;

import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoDocumento;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoPersona;

public record DonanteImportadoEvent(
    String donanteId,
    TipoPersona tipoPersona,
    TipoDocumento tipoDocumento,
    String documento,
    String nombre,
    String email,
    String telefono
) {}
