package ar.edu.utn.frba.ddsi.incentivos.adapters;

import ar.edu.utn.frba.ddsi.incentivos.entities.rankings.RankingMensual;

public interface PublicadorRankingAdapter {

  void publicarRanking(RankingMensual rankingMensual);
}
