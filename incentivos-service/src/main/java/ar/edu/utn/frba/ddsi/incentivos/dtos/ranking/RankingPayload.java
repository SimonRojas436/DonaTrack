package ar.edu.utn.frba.ddsi.incentivos.dtos.ranking;

import java.util.List;

public record RankingPayload(
    String periodo,
    List<DonanteRankingPayload> podio
) {

  public record DonanteRankingPayload(
      String usuario,
      int cantidadMisionesCumplidas,
      int posicion
  ) {}
}
