package ar.edu.utn.frba.ddsi.incentivos.adapters;

import ar.edu.utn.frba.ddsi.incentivos.events.dtos.salientes.CategoriaCambioEvent;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.salientes.MisionCumplidaEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class RabbitEventPublisher {
  private final RabbitTemplate rabbitTemplate;
  private final String exchangeName;
  private final String routingKeyMisionCumplida;
  private final String routingKeyCategoriaCambio;

  public RabbitEventPublisher(
      RabbitTemplate rabbitTemplate,
      @Value("${tpa.exchange.name}") String exchangeName,
      @Value("${tpa.routing-keys.mision-cumplida}") String routingKeyMisionCumplida,
      @Value("${tpa.routing-keys.categoria-cambio}") String routingKeyCategoriaCambio
  ) {
    this.rabbitTemplate = rabbitTemplate;
    this.exchangeName = exchangeName;
    this.routingKeyMisionCumplida = routingKeyMisionCumplida;
    this.routingKeyCategoriaCambio = routingKeyCategoriaCambio;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarMisionCumplida(MisionCumplidaEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyMisionCumplida, event);
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarCategoriaCambio(CategoriaCambioEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyCategoriaCambio, event);
  }
}
