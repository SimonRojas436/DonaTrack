package ar.edu.utn.frba.ddsi.frontend.dtos.misiones;

import ar.edu.utn.frba.ddsi.frontend.dtos.insignias.InsigniaDTO;

public record MisionDTO(
    String id,
    String nombre,
    String descripcion,
    int objetivo,
    InsigniaDTO insignia
) {}
