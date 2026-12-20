package ar.edu.utn.frba.ddsi.frontend.dtos.importaciones;

import java.util.List;

public record ImportacionPageDTO(
    List<ImportacionDTO> content,
    int number,
    int size,
    long totalElements,
    int totalPages,
    boolean first,
    boolean last
) {}
