package ar.edu.utn.frba.ddsi.logistica.adapters.impl;

import ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes.EntregaExitosaEvent;
import ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes.EntregaFallidaEvent;
import ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes.EntregaPreparadaEvent;
import ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes.EntregaTrasladoEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class RabbitEventPublisher {
  private final RabbitTemplate rabbitTemplate;
  private final String exchangeName;
  private final String routingKeyEntregaPreparada;
  private final String routingKeyEntregaInicioTraslado;
  private final String routingKeyEntregaExitosa;
  private final String routingKeyEntregaFallida;

  public RabbitEventPublisher(
      RabbitTemplate rabbitTemplate,
      @Value("${tpa.exchange.name}") String exchangeName,
      @Value("${tpa.routing-keys.entrega-preparada}") String routingKeyEntregaPreparada,
      @Value("${tpa.routing-keys.entrega-inicio-traslado}") String routingKeyEntregaInicioTraslado,
      @Value("${tpa.routing-keys.entrega-exitosa}") String routingKeyEntregaExitosa,
      @Value("${tpa.routing-keys.entrega-fallida}") String routingKeyEntregaFallida
  ) {
    this.rabbitTemplate = rabbitTemplate;
    this.exchangeName = exchangeName;
    this.routingKeyEntregaPreparada = routingKeyEntregaPreparada;
    this.routingKeyEntregaInicioTraslado = routingKeyEntregaInicioTraslado;
    this.routingKeyEntregaExitosa = routingKeyEntregaExitosa;
    this.routingKeyEntregaFallida = routingKeyEntregaFallida;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarPreparacionEntrega(EntregaPreparadaEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyEntregaPreparada, event);
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarTrasladoEntrega(EntregaTrasladoEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyEntregaInicioTraslado, event);
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarExitoEntrega(EntregaExitosaEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyEntregaExitosa, event);
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarFalloEntrega(EntregaFallidaEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyEntregaFallida, event);
  }
}
