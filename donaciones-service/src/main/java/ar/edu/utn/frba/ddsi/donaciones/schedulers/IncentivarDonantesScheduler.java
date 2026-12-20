package ar.edu.utn.frba.ddsi.donaciones.schedulers;

import ar.edu.utn.frba.ddsi.donaciones.services.DonantesService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class IncentivarDonantesScheduler {
  private final DonantesService donantesService;

  public IncentivarDonantesScheduler(
      DonantesService donantesService
  ) {
    this.donantesService = donantesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Scheduled(cron = "0 0 0 * * ?")
  public void incentivarDonantes() {
    donantesService.incentivarDonantesInactivos(20);
  }
}
