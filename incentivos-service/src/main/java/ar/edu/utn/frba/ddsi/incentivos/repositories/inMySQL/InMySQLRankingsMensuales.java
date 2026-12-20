package ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.incentivos.entities.rankings.RankingMensual;
import ar.edu.utn.frba.ddsi.incentivos.repositories.RankingMensualRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.inMySQL.JPA.JPARankingMensualRepository;
import java.time.YearMonth;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLRankingsMensuales implements RankingMensualRepository {
  private final JPARankingMensualRepository jpaRankingMensualRepository;

  public InMySQLRankingsMensuales(
      JPARankingMensualRepository jpaRankingMensualRepository
  ) {
    this.jpaRankingMensualRepository = jpaRankingMensualRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public RankingMensual save(RankingMensual rankingMensual) {
    return jpaRankingMensualRepository.save(rankingMensual);
  }

  @Override
  public Optional<RankingMensual> findByPeriodo(YearMonth periodo) {
    return jpaRankingMensualRepository.findByPeriodo(periodo);
  }

  @Override
  public Optional<RankingMensual> findFirstByOrderByPeriodoDesc() {
    return jpaRankingMensualRepository.findFirstByOrderByPeriodoDesc();
  }

  @Override
  public Page<RankingMensual> findAllByOrderByPeriodoDesc(Pageable pageable) {
    return jpaRankingMensualRepository.findAllByOrderByPeriodoDesc(pageable);
  }

  @Override
  public void deleteById(String id) {
    jpaRankingMensualRepository.deleteById(id);
  }
}
