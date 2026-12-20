package ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion;

import ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion.necesidadesSugeridas.NecesidadSugeridaDTO;
import java.util.List;

public record PropuestaAsignacionDTO(
    String id,
    String donacionSegmentadaId,
    String estado,
    List<NecesidadSugeridaDTO> necesidadesSugeridas
) {}
