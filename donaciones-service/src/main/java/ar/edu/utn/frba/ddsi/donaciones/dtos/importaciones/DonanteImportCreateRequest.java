package ar.edu.utn.frba.ddsi.donaciones.dtos.importaciones;

import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoDocumento;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoPersona;

public record DonanteImportCreateRequest(
    TipoPersona tipoPersona,
    TipoDocumento tipoDocumento,
    String documento,
    String nombre,
    String email,
    String telefono
) {}
