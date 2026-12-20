package ar.edu.utn.frba.ddsi.logistica.events.publishers;

import ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes.EntregaExitosaEvent;
import ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes.EntregaFallidaEvent;
import ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes.EntregaPreparadaEvent;
import ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes.EntregaTrasladoEvent;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class EntregaEventPublisher {
  private final ApplicationEventPublisher applicationEventPublisher;

  public EntregaEventPublisher(
      ApplicationEventPublisher applicationEventPublisher
  ) {
    this.applicationEventPublisher = applicationEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void publicarEntregaPreparada(Entrega entrega) {
    String patente = entrega.getCamion() != null ? entrega.getCamion().getPatente() : null;
    applicationEventPublisher.publishEvent(new EntregaPreparadaEvent(
        entrega.getDonacionId(),
        entrega.getDonanteId(),
        entrega.getDestino().getBeneficiarioId(),
        patente
    ));
  }

  public void publicarTrasladoEntrega(Entrega entrega, String urlMapa) {
    applicationEventPublisher.publishEvent(new EntregaTrasladoEvent(
        entrega.getDonacionId(),
        entrega.getDonanteId(),
        entrega.getDestino().getBeneficiarioId(),
        urlMapa
    ));
  }

  public void publicarExitoEntrega(Entrega entrega, String patente, List<String> urlFotos) {
    applicationEventPublisher.publishEvent(new EntregaExitosaEvent(
        entrega.getDonacionId(),
        entrega.getDonanteId(),
        entrega.getDestino().getBeneficiarioId(),
        patente,
        urlFotos,
        LocalDateTime.now()
    ));
  }

  public void publicarFalloEntrega(Entrega entrega, String motivo) {
    applicationEventPublisher.publishEvent(new EntregaFallidaEvent(
        entrega.getDonacionId(),
        entrega.getDonanteId(),
        entrega.getDestino().getBeneficiarioId(),
        motivo
    ));
  }
}