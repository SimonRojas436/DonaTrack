package ar.edu.utn.frba.ddsi.donaciones.dtos.asignaciones.propuestaAsignacion;

import jakarta.validation.constraints.NotNull;

public record AceptarPropuestaAsignacionRequest(

    @NotNull(message = "El ID de la necesidad sugerida es obligatorio")
    String necesidadSugeridaId
) {}
