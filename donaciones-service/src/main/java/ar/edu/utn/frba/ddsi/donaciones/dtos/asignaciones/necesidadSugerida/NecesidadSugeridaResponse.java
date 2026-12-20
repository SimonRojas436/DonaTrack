package ar.edu.utn.frba.ddsi.donaciones.dtos.asignaciones.necesidadSugerida;

import ar.edu.utn.frba.ddsi.donaciones.entities.asignadores.TipoAlgoritmoAsignacion;

public record NecesidadSugeridaResponse(
    String id,
    String necesidadId,
    String razonSocialBeneficiario,
    String descripcionNecesidad,
    double score,
    TipoAlgoritmoAsignacion tipoAlgoritmoAsignacion,
    boolean seleccionada
) {}
