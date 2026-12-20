package ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion;

import jakarta.validation.constraints.NotNull;

public record AceptarPropuestaAsignacionDTO(

    @NotNull(message = "El ID de la necesidad sugerida es obligatorio")
    String necesidadSugeridaId
) {}
