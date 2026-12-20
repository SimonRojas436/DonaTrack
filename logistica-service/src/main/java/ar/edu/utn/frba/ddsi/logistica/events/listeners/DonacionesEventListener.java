package ar.edu.utn.frba.ddsi.logistica.events.listeners;

import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.lugares.DestinoDTO;
import ar.edu.utn.frba.ddsi.logistica.dtos.lugares.UbicacionDTO;
import ar.edu.utn.frba.ddsi.logistica.events.dtos.entrantes.DonacionAsignadaEvent;
import ar.edu.utn.frba.ddsi.logistica.services.EntregasService;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "${tpa.logistica.queues.donaciones}")
public class DonacionesEventListener {
  private final EntregasService entregasService;

  public DonacionesEventListener(
      EntregasService entregasService
  ) {
    this.entregasService = entregasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @RabbitHandler
  public void atenderDonacionAsignada(DonacionAsignadaEvent event) {
    UbicacionDTO ubicacionDTO = new UbicacionDTO(event.latitudDestino(), event.longitudDestino(), event.direccionDestino());
    DestinoDTO destino = new DestinoDTO(event.beneficiarioId(), ubicacionDTO);

    EntregaCreateRequest entregaCreateRequest = new EntregaCreateRequest(
        event.donacionId(),
        event.donanteId(),
        destino,
        event.pesoKg(),
        event.volumenM3()
    );

    entregasService.crearEntrega(entregaCreateRequest);
  }
}
