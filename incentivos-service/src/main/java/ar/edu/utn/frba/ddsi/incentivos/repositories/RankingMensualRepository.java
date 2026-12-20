package ar.edu.utn.frba.ddsi.incentivos.repositories;

import ar.edu.utn.frba.ddsi.incentivos.entities.rankings.RankingMensual;
import java.time.YearMonth;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RankingMensualRepository {

  RankingMensual save(RankingMensual rankingMensual);

  Optional<RankingMensual> findByPeriodo(YearMonth periodo);

  Optional<RankingMensual> findFirstByOrderByPeriodoDesc();

  Page<RankingMensual> findAllByOrderByPeriodoDesc(Pageable pageable);

  void deleteById(String id);
}
