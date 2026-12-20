package ar.edu.utn.frba.ddsi.frontend.dtos.rankings;

import java.util.List;

public record RankingPageDTO(
    List<RankingDTO> content,
    int number,
    int size,
    long totalElements,
    int totalPages,
    boolean first,
    boolean last
) {}
