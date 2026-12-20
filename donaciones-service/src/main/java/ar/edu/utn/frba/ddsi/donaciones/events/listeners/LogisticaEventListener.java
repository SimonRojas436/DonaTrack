package ar.edu.utn.frba.ddsi.donaciones.events.listeners;

import ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes.EntregaExitosaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes.EntregaFallidaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes.EntregaPreparadaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes.EntregaTrasladoEvent;
import ar.edu.utn.frba.ddsi.donaciones.services.DonacionesSegmentadasService;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "${tpa.donaciones.queues.logistica}")
public class LogisticaEventListener {
  private final DonacionesSegmentadasService donacionesSegmentadasService;

  public LogisticaEventListener(
      DonacionesSegmentadasService donacionesSegmentadasService
  ) {
    this.donacionesSegmentadasService = donacionesSegmentadasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @RabbitHandler
  public void procesarEntregaPreparada(EntregaPreparadaEvent event) {
    donacionesSegmentadasService.registrarDonacionPreparadaPorId(event.donacionId());
  }

  @RabbitHandler
  public void procesarEntregaTraslado(EntregaTrasladoEvent event) {
    donacionesSegmentadasService.registrarDonacionInicioTrasladoPorId(event.donacionId(), event.urlMapa());
  }

  @RabbitHandler
  public void procesarEntregaExitosa(EntregaExitosaEvent event) {
    donacionesSegmentadasService.registrarDonacionExitosaPorId(event.donacionId(), event.fechaHora(), event.camionPatente());
  }

  @RabbitHandler
  public void procesarEntregaFallida(EntregaFallidaEvent event) {
    donacionesSegmentadasService.registrarDonacionFallidaPorId(event.donacionId(), event.motivo());
  }
}