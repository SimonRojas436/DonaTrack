package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.RankingsAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.rankings.RankingDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.rankings.RankingPageDTO;
import org.springframework.stereotype.Service;

@Service
public class RankingsService {
  private final RankingsAdapter rankingsAdapter;

  public RankingsService(
      RankingsAdapter rankingsAdapter
  ) {
    this.rankingsAdapter = rankingsAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public RankingDTO obtenerRankingActual() {
    return rankingsAdapter.obtenerRankingActual();
  }

  public RankingDTO obtenerRankingPorPeriodo(String periodo) {
    return rankingsAdapter.obtenerRankingPorPeriodo(periodo);
  }
  
  public RankingPageDTO obtenerRankingsHistoricos(int page, int size) {
    return rankingsAdapter.obtenerRankingsHistoricos(page, size);
  }
}
