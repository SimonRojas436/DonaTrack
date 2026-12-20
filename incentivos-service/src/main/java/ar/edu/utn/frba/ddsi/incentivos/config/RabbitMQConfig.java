package ar.edu.utn.frba.ddsi.incentivos.config;

import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.CredencialesGeneradasEvent;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.DonacionCreadaEvent;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.DonacionEntregadaEvent;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.DonanteCreadoEvent;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.salientes.CategoriaCambioEvent;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.salientes.MisionCumplidaEvent;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.amqp.core.Declarables;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.MessageConverter;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.HashMap;
import java.util.Map;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.DefaultClassMapper;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;

@Configuration
public class RabbitMQConfig {

  @Value("${tpa.exchange.name}")
  private String exchangeName;

  @Value("${tpa.incentivos.queues.donaciones}")
  private String queueDonaciones;

  @Value("${tpa.incentivos.queues.autenticacion}")
  private String queueAutenticacion;

  @Value("${tpa.incentivos.queues.hitos}")
  private String queueHitos;

  @Value("${tpa.incentivos.queues.rankings}")
  private String queueRankings;

  @Value("${tpa.routing-keys.donacion-creada}")
  private String routingKeyDonacionCreada;

  @Value("${tpa.routing-keys.donacion-entregada}")
  private String routingKeyDonacionEntregada;

  @Value("${tpa.routing-keys.donante-creado}")
  private String routingKeyDonanteCreado;

  @Value("${tpa.routing-keys.usuario-credenciales-generadas}")
  private String routingKeyUsuarioCredencialesGeneradas;

  @Value("${tpa.routing-keys.mision-cumplida}")
  private String routingKeyMisionCumplida;

  @Value("${tpa.routing-keys.categoria-cambio}")
  private String routingKeyCategoriaCambio;

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public TopicExchange tpaExchange() {
    return new TopicExchange(exchangeName, true, false);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public Queue incentivosQueueDonaciones() { return QueueBuilder.durable(queueDonaciones).build(); }

  @Bean
  public Queue incentivosQueueAutenticacion() { return QueueBuilder.durable(queueAutenticacion).build(); }

  @Bean
  public Queue incentivosQueueHitos() { return QueueBuilder.durable(queueHitos).build(); }

  @Bean
  public Queue incentivosQueueRanking() { return QueueBuilder.durable(queueRankings).build(); }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public Declarables bindingsDonaciones(Queue incentivosQueueDonaciones, TopicExchange topicExchange) {
    return new Declarables(
        BindingBuilder.bind(incentivosQueueDonaciones).to(topicExchange).with(routingKeyDonacionCreada),
        BindingBuilder.bind(incentivosQueueDonaciones).to(topicExchange).with(routingKeyDonacionEntregada),
        BindingBuilder.bind(incentivosQueueDonaciones).to(topicExchange).with(routingKeyDonanteCreado)
    );
  }

  @Bean
  public Declarables bindingAutenticacion(Queue incentivosQueueAutenticacion, TopicExchange tpaExchange) {
    return new Declarables(
        BindingBuilder.bind(incentivosQueueAutenticacion).to(tpaExchange).with(routingKeyUsuarioCredencialesGeneradas)
    );
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public ObjectMapper objectMapper() {
    ObjectMapper mapper = Jackson2ObjectMapperBuilder.json()
        .modulesToInstall(new JavaTimeModule())
        .featuresToDisable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
        .build();
    mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    return mapper;
  }

  @Bean
  public DefaultClassMapper classMapper() {
    DefaultClassMapper classMapper = new DefaultClassMapper();
    classMapper.setTrustedPackages("*");
    classMapper.setIdClassMapping(getEventMappings());
    return classMapper;
  }

  @Bean
  public MessageConverter jsonMessageConverter(ObjectMapper objectMapper, DefaultClassMapper classMapper) {
    Jackson2JsonMessageConverter converter = new Jackson2JsonMessageConverter(objectMapper);
    converter.setClassMapper(classMapper);
    return converter;
  }

  private Map<String, Class<?>> getEventMappings() {
    Map<String, Class<?>> mappings = new HashMap<>();

    // Eventos ENTRANTES
    mappings.put(routingKeyDonanteCreado, DonanteCreadoEvent.class);
    mappings.put(routingKeyUsuarioCredencialesGeneradas, CredencialesGeneradasEvent.class);
    mappings.put(routingKeyDonacionCreada, DonacionCreadaEvent.class);
    mappings.put(routingKeyDonacionEntregada, DonacionEntregadaEvent.class);

    // Eventos SALIENTES
    mappings.put(routingKeyMisionCumplida, MisionCumplidaEvent.class);
    mappings.put(routingKeyCategoriaCambio, CategoriaCambioEvent.class);

    return mappings;
  }
}
