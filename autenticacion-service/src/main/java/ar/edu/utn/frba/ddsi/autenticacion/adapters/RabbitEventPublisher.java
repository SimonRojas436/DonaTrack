package ar.edu.utn.frba.ddsi.autenticacion.adapters;

import ar.edu.utn.frba.ddsi.autenticacion.events.dtos.salientes.CredencialesGeneradasEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class RabbitEventPublisher {
  private final RabbitTemplate rabbitTemplate;
  private final String exchangeName;
  private final String routingKeyCredencialesGeneradas;

  public RabbitEventPublisher(
      RabbitTemplate rabbitTemplate,
      @Value("${tpa.exchange.name}") String exchangeName,
      @Value("${tpa.routing-keys.usuario-credenciales-generadas}") String routingKeyCredencialesGeneradas
  ) {
    this.rabbitTemplate = rabbitTemplate;
    this.exchangeName = exchangeName;
    this.routingKeyCredencialesGeneradas = routingKeyCredencialesGeneradas;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarCredencialesGeneradas(CredencialesGeneradasEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyCredencialesGeneradas, event);
  }
}
