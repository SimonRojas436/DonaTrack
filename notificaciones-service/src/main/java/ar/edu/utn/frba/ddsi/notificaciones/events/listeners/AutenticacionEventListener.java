package ar.edu.utn.frba.ddsi.notificaciones.events.listeners;

import ar.edu.utn.frba.ddsi.notificaciones.entities.plantillas.AutenticacionPlantillaFactory;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.CredencialesGeneradasEvent;
import ar.edu.utn.frba.ddsi.notificaciones.services.DestinatariosService;
import ar.edu.utn.frba.ddsi.notificaciones.services.NotificacionesService;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "${tpa.notificaciones.queues.autenticacion}")
public class AutenticacionEventListener {
  private final DestinatariosService destinatariosService;
  private final NotificacionesService notificacionesService;
  private final AutenticacionPlantillaFactory autenticacionPlantillaFactory;

  public AutenticacionEventListener(
      DestinatariosService destinatariosService,
      NotificacionesService notificacionesService,
      AutenticacionPlantillaFactory autenticacionPlantillaFactory
  ) {
    this.destinatariosService = destinatariosService;
    this.notificacionesService = notificacionesService;
    this.autenticacionPlantillaFactory = autenticacionPlantillaFactory;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @RabbitHandler
  public void atenderCredencialesGeneradas(CredencialesGeneradasEvent event) {
    destinatariosService.crearDestinatario(event);
    notificacionesService.crearNotificacion(autenticacionPlantillaFactory.crearNotificacionCredenciales(event));
  }
}