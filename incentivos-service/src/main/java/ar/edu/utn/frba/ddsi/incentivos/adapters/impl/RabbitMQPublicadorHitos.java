package ar.edu.utn.frba.ddsi.incentivos.adapters.impl;

import ar.edu.utn.frba.ddsi.incentivos.adapters.PublicadorHitosAdapter;
import ar.edu.utn.frba.ddsi.incentivos.dtos.hitos.HitoPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class RabbitMQPublicadorHitos implements PublicadorHitosAdapter {
  private final RabbitTemplate rabbitTemplate;
  private final String hitosQueue;

  public RabbitMQPublicadorHitos(
      RabbitTemplate rabbitTemplate,
      @Value("${tpa.incentivos.queues.hitos}") String hitosQueue
  ) {
    this.rabbitTemplate = rabbitTemplate;
    this.hitosQueue = hitosQueue;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public void publicarHito(String usuario, String insignia, String descripcion) {
    HitoPayload payload = new HitoPayload(usuario, insignia, descripcion);

    try {
      rabbitTemplate.convertAndSend(hitosQueue, payload);
      log.info("📡 [RABBITMQ] Hito publicado en la cola <{}> para el usuario <{}>", hitosQueue, usuario);
    } catch (Exception e) {
      log.error("⚠️ [RABBITMQ] Error al publicar el hito en la cola: {}", e.getMessage());
    }
  }
}