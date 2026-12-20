package ar.edu.utn.frba.ddsi.frontend.dtos.donaciones;

import java.util.List;

public record DonacionPageDTO(
    List<DonacionDTO> content,
    int number,
    int size,
    long totalElements,
    int totalPages,
    boolean first,
    boolean last
) {}
