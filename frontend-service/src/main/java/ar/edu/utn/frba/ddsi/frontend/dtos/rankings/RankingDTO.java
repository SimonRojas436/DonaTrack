package ar.edu.utn.frba.ddsi.frontend.dtos.rankings;

import java.util.List;

public record RankingDTO(
    String id,
    String periodo,
    List<DonanteRankingDTO> posiciones
) {}
