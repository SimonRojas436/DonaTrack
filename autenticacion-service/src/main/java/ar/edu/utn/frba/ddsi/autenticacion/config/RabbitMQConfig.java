package ar.edu.utn.frba.ddsi.autenticacion.config;

import ar.edu.utn.frba.ddsi.autenticacion.events.dtos.entrantes.DonanteImportadoEvent;
import ar.edu.utn.frba.ddsi.autenticacion.events.dtos.salientes.CredencialesGeneradasEvent;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.amqp.core.Declarables;
import org.springframework.amqp.support.converter.MessageConverter;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.HashMap;
import java.util.Map;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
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

  @Value("${tpa.autenticacion.queues.donaciones}")
  private String queueDonaciones;

  @Value("${tpa.routing-keys.donante-importado}")
  private String routingKeyDonanteImportado;

  @Value("${tpa.routing-keys.usuario-credenciales-generadas}")
  private String routingKeyCredencialesGeneradas;

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public TopicExchange tpaExchange() {
    return new TopicExchange(exchangeName, true, false);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public Queue autenticacionQueueDonaciones() {
    return QueueBuilder.durable(queueDonaciones).build();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public Declarables bindingsDonaciones(Queue autenticacionQueueDonaciones, TopicExchange autenticacionExchange) {
    return new Declarables(
        BindingBuilder.bind(autenticacionQueueDonaciones).to(autenticacionExchange).with(routingKeyDonanteImportado)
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
    mappings.put(routingKeyDonanteImportado, DonanteImportadoEvent.class);

    // Eventos SALIENTES
    mappings.put(routingKeyCredencialesGeneradas, CredencialesGeneradasEvent.class);

    return mappings;
  }
}
