package ar.edu.utn.frba.ddsi.incentivos.repositories.inMemory;

import ar.edu.utn.frba.ddsi.incentivos.entities.rankings.RankingMensual;
import ar.edu.utn.frba.ddsi.incentivos.repositories.RankingMensualRepository;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

//@Service
public class InMemoryRankingsMensuales implements RankingMensualRepository {
  private final List<RankingMensual> rankingsMensuales = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public RankingMensual save(RankingMensual rankingMensual) {
    if (rankingMensual.getId() == null) {
      // rankingMensual.setId(UUID.randomUUID().toString());
      rankingsMensuales.add(rankingMensual);
      return rankingMensual;
    }
    deleteById(rankingMensual.getId());
    rankingsMensuales.add(rankingMensual);
    return rankingMensual;
  }

  @Override
  public Optional<RankingMensual> findByPeriodo(YearMonth periodo) {
    return Optional.empty();
  }

  @Override
  public Optional<RankingMensual> findFirstByOrderByPeriodoDesc() {
    return rankingsMensuales.stream()
        .sorted((r1, r2) -> r2.getPeriodo().compareTo(r1.getPeriodo()))
        .findFirst();
  }

  @Override
  public Page<RankingMensual> findAllByOrderByPeriodoDesc(Pageable pageable) {
    return null;
  }

  @Override
  public void deleteById(String id) {
    rankingsMensuales.removeIf(d -> d.getId().equals(id));
  }
}
