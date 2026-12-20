package ar.edu.utn.frba.ddsi.donaciones.adapters.impl;

import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.BeneficiarioCreadoEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonacionAsignadaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonacionCreadaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonacionEntregadaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonanteCreadoEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonanteImportadoEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonanteInactivoEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.NuevaImportacionEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class RabbitEventPublisher {
  private final RabbitTemplate rabbitTemplate;
  private final String exchangeName;
  private final String routingKeyDonanteCreado;
  private final String routingKeyDonanteImportado;
  private final String routingKeyBeneficiarioCreado;
  private final String routingKeyDonacionCreada;
  private final String routingKeyDonacionAsignada;
  private final String routingKeyDonacionEntregada;
  private final String routingKeyDonanteInactivo;
  private final String routingKeyNuevaImportacion;

  public RabbitEventPublisher(
      RabbitTemplate rabbitTemplate,
      @Value("${tpa.exchange.name}") String exchangeName,
      @Value("${tpa.routing-keys.donante-creado}") String routingKeyDonanteCreado,
      @Value("${tpa.routing-keys.donante-importado}") String routingKeyDonanteImportado,
      @Value("${tpa.routing-keys.beneficiario-creado}") String routingKeyBeneficiarioCreado,
      @Value("${tpa.routing-keys.donacion-creada}") String routingKeyDonacionCreada,
      @Value("${tpa.routing-keys.donacion-asignada}") String routingKeyDonacionAsignada,
      @Value("${tpa.routing-keys.donacion-entregada:donacion.entregada}") String routingKeyDonacionEntregada,
      @Value("${tpa.routing-keys.donante-inactivo}") String routingKeyDonanteInactivo,
      @Value("${tpa.routing-keys.nueva-importacion}") String routingKeyNuevaImportacion
  ) {
    this.rabbitTemplate = rabbitTemplate;
    this.exchangeName = exchangeName;
    this.routingKeyDonanteCreado = routingKeyDonanteCreado;
    this.routingKeyDonanteImportado = routingKeyDonanteImportado;
    this.routingKeyBeneficiarioCreado = routingKeyBeneficiarioCreado;
    this.routingKeyDonacionCreada = routingKeyDonacionCreada;
    this.routingKeyDonacionAsignada = routingKeyDonacionAsignada;
    this.routingKeyDonacionEntregada = routingKeyDonacionEntregada;
    this.routingKeyDonanteInactivo = routingKeyDonanteInactivo;
    this.routingKeyNuevaImportacion = routingKeyNuevaImportacion;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarDonanteCreado(DonanteCreadoEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyDonanteCreado, event);
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarDonanteImportado(DonanteImportadoEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyDonanteImportado, event);
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarBeneficiarioCreado(BeneficiarioCreadoEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyBeneficiarioCreado, event);
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarDonacionRegistrada(DonacionCreadaEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyDonacionCreada, event);
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarDonacionAsignada(DonacionAsignadaEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyDonacionAsignada, event);
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarDonacionEntregada(DonacionEntregadaEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyDonacionEntregada, event);
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarDonanteInactivo(DonanteInactivoEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyDonanteInactivo, event);
  }

  @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
  public void publicarNuevaImportacion(NuevaImportacionEvent event) {
    rabbitTemplate.convertAndSend(exchangeName, routingKeyNuevaImportacion, event);
  }
}