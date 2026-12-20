package ar.edu.utn.frba.ddsi.logistica.schedulers;

import ar.edu.utn.frba.ddsi.logistica.services.PlanificacionService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class PlanificacionScheduler {
  private PlanificacionService planificacionService;

  public PlanificacionScheduler(
      PlanificacionService planificacionService
  ) {
    this.planificacionService = planificacionService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Scheduled(cron = "0 0 2 * * * ")
  public void planificarRutas() {
    planificacionService.crearPlanificacion();
  }

}
