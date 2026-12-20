package ar.edu.utn.frba.ddsi.notificaciones.events.listeners;

import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.CategoriaCambioEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.MisionCumplidaEvent;
import ar.edu.utn.frba.ddsi.notificaciones.entities.plantillas.IncentivosPlantillaFactory;
import ar.edu.utn.frba.ddsi.notificaciones.services.NotificacionesService;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "${tpa.notificaciones.queues.incentivos}")
public class IncentivosEventListener {
  private final NotificacionesService notificacionesService;
  private final IncentivosPlantillaFactory incentivosPlantillaFactory;

  public IncentivosEventListener(
      NotificacionesService notificacionesService,
      IncentivosPlantillaFactory incentivosPlantillaFactory
  ) {
    this.notificacionesService = notificacionesService;
    this.incentivosPlantillaFactory = incentivosPlantillaFactory;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @RabbitHandler
  public void procesarMisionCumplida(MisionCumplidaEvent event) {
    notificacionesService.crearNotificacion(incentivosPlantillaFactory.crearMisionCumplida(event));
  }

  @RabbitHandler
  public void procesarCategoriaCambio(CategoriaCambioEvent event) {
    notificacionesService.crearNotificacion(incentivosPlantillaFactory.crearCategoriaCambio(event));
  }
}
