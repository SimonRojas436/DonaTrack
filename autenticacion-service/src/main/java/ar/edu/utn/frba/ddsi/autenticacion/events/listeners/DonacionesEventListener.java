package ar.edu.utn.frba.ddsi.autenticacion.events.listeners;

import ar.edu.utn.frba.ddsi.autenticacion.events.dtos.entrantes.DonanteImportadoEvent;
import ar.edu.utn.frba.ddsi.autenticacion.services.AutenticacionesService;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "${tpa.autenticacion.queues.donaciones}")
public class DonacionesEventListener {
  private final AutenticacionesService autenticacionesService;

  public DonacionesEventListener(
      AutenticacionesService autenticacionesService
  ) {
    this.autenticacionesService = autenticacionesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @RabbitHandler
  public void procesarDonanteImportado(DonanteImportadoEvent event) {
    autenticacionesService.generarCredencialesAcceso(event);
  }
}
