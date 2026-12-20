package ar.edu.utn.frba.ddsi.incentivos.services;

import ar.edu.utn.frba.ddsi.incentivos.dtos.ranking.RankingMensualResponse;
import java.time.YearMonth;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RankingMensualService {

  void crearRankingMensual(YearMonth periodo);

  RankingMensualResponse obtenerRankingActual();

  RankingMensualResponse obtenerRankingPorPeriodo(YearMonth periodo);

  Page<RankingMensualResponse> obtenerRankings(Pageable pageable);
}
