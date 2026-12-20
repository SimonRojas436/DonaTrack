package ar.edu.utn.frba.ddsi.notificaciones.events.listeners;

import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.BeneficiarioCreadoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.DonacionAsignadaEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.DonanteCreadoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.DonanteInactivoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.entities.plantillas.DonacionesPlantillaFactory;
import ar.edu.utn.frba.ddsi.notificaciones.services.DestinatariosService;
import ar.edu.utn.frba.ddsi.notificaciones.services.NotificacionesService;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "${tpa.notificaciones.queues.donaciones}")
public class DonacionesEventListener {
  private final DestinatariosService destinatariosService;
  private final NotificacionesService notificacionesService;
  private final DonacionesPlantillaFactory donacionesPlantillaFactory;

  public DonacionesEventListener(
      DestinatariosService destinatariosService,
      NotificacionesService notificacionesService,
      DonacionesPlantillaFactory donacionesPlantillaFactory
  ) {
    this.destinatariosService = destinatariosService;
    this.notificacionesService = notificacionesService;
    this.donacionesPlantillaFactory = donacionesPlantillaFactory;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @RabbitHandler
  public void atenderDonanteCreado(DonanteCreadoEvent event) {
    destinatariosService.crearDestinatario(event);
  }

  @RabbitHandler
  public void atenderBeneficiarioCreado(BeneficiarioCreadoEvent event) {
    destinatariosService.crearDestinatario(event);
  }

  @RabbitHandler
  public void atenderDonacionAsignada(DonacionAsignadaEvent event) {
    donacionesPlantillaFactory.crearDonacionAsignada(event).forEach(notificacionesService::crearNotificacion);
  }

  @RabbitHandler
  public void atenderDonanteInactivo(DonanteInactivoEvent event) {
    notificacionesService.crearNotificacion(donacionesPlantillaFactory.crearInactivoEvent(event));
  }
}
