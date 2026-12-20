package ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion;

import java.util.List;

public record PropuestaAsignacionPageDTO(
    List<PropuestaAsignacionDTO> content,
    int number,
    int size,
    long totalElements,
    int totalPages,
    boolean first,
    boolean last
) {}
