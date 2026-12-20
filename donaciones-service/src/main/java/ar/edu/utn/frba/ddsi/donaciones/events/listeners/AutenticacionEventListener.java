package ar.edu.utn.frba.ddsi.donaciones.events.listeners;

import ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes.CredencialesGeneradasEvent;
import ar.edu.utn.frba.ddsi.donaciones.services.DonantesService;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "${tpa.donaciones.queues.autenticacion}")
public class AutenticacionEventListener {
  private final DonantesService donantesService;

  public AutenticacionEventListener(DonantesService donantesService) {
    this.donantesService = donantesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @RabbitHandler
  public void procesarCredencialesGeneradas(CredencialesGeneradasEvent event) {
    donantesService.vincularUsuarioDonantePorId(event.donanteId(), event.usuarioId());
  }
}
