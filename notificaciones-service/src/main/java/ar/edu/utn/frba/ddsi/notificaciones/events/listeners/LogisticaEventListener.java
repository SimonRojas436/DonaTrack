package ar.edu.utn.frba.ddsi.notificaciones.events.listeners;

import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.EntregaExitosaEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.EntregaFallidaEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.EntregaTrasladoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.entities.plantillas.LogisticaPlantillaFactory;
import ar.edu.utn.frba.ddsi.notificaciones.services.NotificacionesService;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "${tpa.notificaciones.queues.logistica}")
public class LogisticaEventListener {
  private final NotificacionesService notificacionesService;
  private final LogisticaPlantillaFactory logisticaPlantillaFactory;

  public LogisticaEventListener(
      NotificacionesService notificacionesService,
      LogisticaPlantillaFactory logisticaPlantillaFactory
  ) {
    this.notificacionesService = notificacionesService;
    this.logisticaPlantillaFactory = logisticaPlantillaFactory;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @RabbitHandler
  public void procesarEntregaTraslado(EntregaTrasladoEvent event) {
    logisticaPlantillaFactory.crearEntregaTraslado(event).forEach(notificacionesService::crearNotificacion);
  }

  @RabbitHandler
  public void atenderEntregaExitosa(EntregaExitosaEvent event) {
    logisticaPlantillaFactory.crearEntregaExitosa(event).forEach(notificacionesService::crearNotificacion);
  }

  @RabbitHandler
  public void atenderEntregaFallida(EntregaFallidaEvent event) {
    logisticaPlantillaFactory.crearEntregaFallida(event).forEach(notificacionesService::crearNotificacion);
  }
}
