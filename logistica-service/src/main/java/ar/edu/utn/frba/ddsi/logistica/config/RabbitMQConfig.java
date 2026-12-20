package ar.edu.utn.frba.ddsi.logistica.config;

import ar.edu.utn.frba.ddsi.logistica.events.dtos.entrantes.DonacionAsignadaEvent;
import ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes.EntregaPreparadaEvent;
import ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes.EntregaTrasladoEvent;
import ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes.EntregaExitosaEvent;
import ar.edu.utn.frba.ddsi.logistica.events.dtos.salientes.EntregaFallidaEvent;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.util.HashMap;
import java.util.Map;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Declarables;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.DefaultClassMapper;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;

@Configuration
public class RabbitMQConfig {

  @Value("${tpa.exchange.name}")
  private String exchangeName;

  @Value("${tpa.logistica.queues.donaciones}")
  private String queueDonaciones;

  @Value("${tpa.routing-keys.donacion-asignada}")
  private String routingKeyDonacionAsignada;

  @Value("${tpa.routing-keys.entrega-preparada}")
  private String routingKeyEntregaPreparada;

  @Value("${tpa.routing-keys.entrega-inicio-traslado}")
  private String routingKeyEntregaInicioTraslado;

  @Value("${tpa.routing-keys.entrega-exitosa}")
  private String routingKeyEntregaExitosa;

  @Value("${tpa.routing-keys.entrega-fallida}")
  private String routingKeyEntregaFallida;

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public TopicExchange tpaExchange() {
    return new TopicExchange(exchangeName, true, false);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public Queue logisticaQueueDonaciones() {
    return QueueBuilder.durable(queueDonaciones).build();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public Declarables bindingDonaciones(Queue logisticaQueueDonaciones, TopicExchange topicExchange) {
    return new Declarables(
        BindingBuilder.bind(logisticaQueueDonaciones).to(topicExchange).with(routingKeyDonacionAsignada)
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
    mappings.put(routingKeyDonacionAsignada, DonacionAsignadaEvent.class);

    // Eventos SALIENTES
    mappings.put(routingKeyEntregaPreparada, EntregaPreparadaEvent.class);
    mappings.put(routingKeyEntregaInicioTraslado, EntregaTrasladoEvent.class);
    mappings.put(routingKeyEntregaExitosa, EntregaExitosaEvent.class);
    mappings.put(routingKeyEntregaFallida, EntregaFallidaEvent.class);

    return mappings;
  }

  @Bean
  public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter jsonMessageConverter) {
    RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
    rabbitTemplate.setMessageConverter(jsonMessageConverter);
    return rabbitTemplate;
  }
}