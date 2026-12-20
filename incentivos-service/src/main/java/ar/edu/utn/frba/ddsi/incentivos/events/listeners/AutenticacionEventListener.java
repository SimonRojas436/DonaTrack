package ar.edu.utn.frba.ddsi.incentivos.events.listeners;

import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.DonanteCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.CredencialesGeneradasEvent;
import ar.edu.utn.frba.ddsi.incentivos.services.DonantesService;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "${tpa.incentivos.queues.autenticacion}")
public class AutenticacionEventListener {
  private final DonantesService donantesService;

  public AutenticacionEventListener(
      DonantesService donantesService
  ) {
    this.donantesService = donantesService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @RabbitHandler
  public void manejarCredencialesGeneradas(CredencialesGeneradasEvent event) {
    DonanteCreateRequest donanteCreateRequest = new DonanteCreateRequest(event.donanteId(), event.usuarioId(), event.nombre());
    donantesService.crearDonante(donanteCreateRequest);
  }
}
