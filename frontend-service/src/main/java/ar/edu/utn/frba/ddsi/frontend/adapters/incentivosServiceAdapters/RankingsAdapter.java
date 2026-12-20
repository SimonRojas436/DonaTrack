package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.rankings.RankingDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.rankings.RankingPageDTO;

public interface RankingsAdapter {

  RankingDTO obtenerRankingActual();

  RankingDTO obtenerRankingPorPeriodo(String periodo);

  RankingPageDTO obtenerRankingsHistoricos(int page, int size);
}
