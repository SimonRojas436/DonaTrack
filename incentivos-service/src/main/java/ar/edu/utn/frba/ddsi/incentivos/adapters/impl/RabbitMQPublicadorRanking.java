package ar.edu.utn.frba.ddsi.incentivos.adapters.impl;

import ar.edu.utn.frba.ddsi.incentivos.adapters.PublicadorRankingAdapter;
import ar.edu.utn.frba.ddsi.incentivos.dtos.ranking.RankingPayload;
import ar.edu.utn.frba.ddsi.incentivos.entities.rankings.RankingMensual;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class RabbitMQPublicadorRanking implements PublicadorRankingAdapter {
  private final RabbitTemplate rabbitTemplate;
  private final String rankingQueue;

  public RabbitMQPublicadorRanking(
      RabbitTemplate rabbitTemplate,
      @Value("${tpa.incentivos.queues.rankings}") String rankingQueue
  ) {
    this.rabbitTemplate = rabbitTemplate;
    this.rankingQueue = rankingQueue;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public void publicarRanking(RankingMensual rankingMensual) {
    List<RankingPayload.DonanteRankingPayload> podio = rankingMensual.getPosiciones().stream()
        .map(d -> new RankingPayload.DonanteRankingPayload(
            d.getDonante().getNombre(),
            d.getCantidadMisiones(),
            d.getPosicion()
        ))
        .toList();

    RankingPayload payload = new RankingPayload(rankingMensual.getPeriodo().toString(), podio);

    try {
      rabbitTemplate.convertAndSend(rankingQueue, payload);
      log.info("📡 [RABBITMQ] Ranking del período <{}> publicado en la cola <{}>", rankingMensual.getPeriodo(), rankingQueue);
    } catch (Exception e) {
      log.error("⚠️ [RABBITMQ] Error al publicar el ranking en RabbitMQ: {}", e.getMessage());
    }
  }
}
