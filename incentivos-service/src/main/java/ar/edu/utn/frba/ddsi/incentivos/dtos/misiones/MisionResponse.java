package ar.edu.utn.frba.ddsi.incentivos.dtos.misiones;

import ar.edu.utn.frba.ddsi.incentivos.dtos.insignias.InsigniaResponse;

public record MisionResponse(
    String id,
    String nombre,
    String descripcion,
    int objetivo,
    InsigniaResponse insignia
) {}
