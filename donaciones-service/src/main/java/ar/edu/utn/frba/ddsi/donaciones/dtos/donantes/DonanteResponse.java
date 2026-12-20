package ar.edu.utn.frba.ddsi.donaciones.dtos.donantes;

import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoDocumento;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoPersona;

public record DonanteResponse(
    String id,
    TipoPersona tipoPersona,
    String nombre,
    TipoDocumento tipoDocumento,
    String documento,
    String email
) {}