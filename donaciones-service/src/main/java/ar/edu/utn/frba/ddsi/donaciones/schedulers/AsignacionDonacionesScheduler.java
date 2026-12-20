package ar.edu.utn.frba.ddsi.donaciones.schedulers;

import ar.edu.utn.frba.ddsi.donaciones.services.DonacionesSegmentadasService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AsignacionDonacionesScheduler {
  private final DonacionesSegmentadasService donacionesSegmentadasService;

  public AsignacionDonacionesScheduler(
      DonacionesSegmentadasService donacionesSegmentadasService
  ) {
    this.donacionesSegmentadasService = donacionesSegmentadasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Scheduled(cron = "0 0 2 * * *")
  public void ejecutarAlgoritmosDeAsignacion() {
    donacionesSegmentadasService.ejecutarAlgoritmos();
  }
}