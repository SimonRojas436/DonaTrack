package ar.edu.utn.frba.ddsi.donaciones.dtos.asignaciones.propuestaAsignacion;

import ar.edu.utn.frba.ddsi.donaciones.dtos.asignaciones.necesidadSugerida.NecesidadSugeridaResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.EstadoAsignacion;
import java.util.List;

public record PropuestaAsignacionResponse(
    String id,
    String donacionSegmentadaId,
    EstadoAsignacion estado,
    List<NecesidadSugeridaResponse> necesidadesSugeridas
) {}
