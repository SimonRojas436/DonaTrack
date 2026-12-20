package ar.edu.utn.frba.ddsi.incentivos.schedulers;

import ar.edu.utn.frba.ddsi.incentivos.services.RankingMensualService;
import java.time.YearMonth;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class GenerarRankingDonantesScheduler {
  private final RankingMensualService rankingMensualService;

  public GenerarRankingDonantesScheduler(
      RankingMensualService rankingMensualService
  ) {
    this.rankingMensualService = rankingMensualService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Scheduled(cron = "0 0 0 1 * ?")
  public void generarRankingDonante() {
    YearMonth periodoAnterior = YearMonth.now().minusMonths(1);
    rankingMensualService.crearRankingMensual(periodoAnterior);
  }
}
