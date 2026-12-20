package ar.edu.utn.frba.ddsi.incentivos.dtos.ranking;

import java.util.List;

public record RankingMensualResponse(
    String id,
    String periodo,
    List<DonanteRankingResponse> posiciones
) {}
