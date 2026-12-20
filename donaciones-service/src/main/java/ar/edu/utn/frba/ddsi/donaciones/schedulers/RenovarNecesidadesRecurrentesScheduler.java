package ar.edu.utn.frba.ddsi.donaciones.schedulers;

import ar.edu.utn.frba.ddsi.donaciones.services.NecesidadesService;
import java.time.LocalDate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class RenovarNecesidadesRecurrentesScheduler {
  private final NecesidadesService necesidadesService;

  public RenovarNecesidadesRecurrentesScheduler(
      NecesidadesService necesidadesService
  ) {
    this.necesidadesService = necesidadesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Scheduled(cron = "0 0 0 * * *")
  public void renovarNecesidadesRecurrentes() {
    LocalDate fechaReferencia = LocalDate.now();
    necesidadesService.renovarNecesidadesRecurrentes(fechaReferencia);
  }
}
