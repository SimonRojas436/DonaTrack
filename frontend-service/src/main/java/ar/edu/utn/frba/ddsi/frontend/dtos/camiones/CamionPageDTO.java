package ar.edu.utn.frba.ddsi.frontend.dtos.camiones;

import java.util.List;

public record CamionPageDTO(
    List<CamionDTO> content,
    int number,
    int size,
    long totalElements,
    int totalPages,
    boolean first,
    boolean last
) {}
