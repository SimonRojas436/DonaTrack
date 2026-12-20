package ar.edu.utn.frba.ddsi.donaciones.config;

import ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes.CredencialesGeneradasEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes.EntregaExitosaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes.EntregaFallidaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes.EntregaPreparadaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes.EntregaTrasladoEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.BeneficiarioCreadoEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonacionAsignadaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonacionCreadaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonacionEntregadaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonanteCreadoEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonanteImportadoEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonanteInactivoEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.NuevaImportacionEvent;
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

  @Value("${tpa.donaciones.queues.logistica}")
  private String queueLogistica;

  @Value("${tpa.donaciones.queues.importaciones}")
  private String queueImportaciones;

  @Value("${tpa.donaciones.queues.autenticacion}")
  private String queueAutenticacion;

  @Value("${tpa.routing-keys.donante-creado}")
  private String routingKeyDonanteCreado;

  @Value("${tpa.routing-keys.donante-importado}")
  private String routingKeyDonanteImportado;

  @Value("${tpa.routing-keys.beneficiario-creado}")
  private String routingKeyBeneficiarioCreado;

  @Value("${tpa.routing-keys.donacion-creada}")
  private String routingKeyDonacionCreada;

  @Value("${tpa.routing-keys.donacion-asignada}")
  private String routingKeyDonacionAsignada;

  @Value("${tpa.routing-keys.donacion-entregada}")
  private String routingKeyDonacionEntregada;

  @Value("${tpa.routing-keys.donante-inactivo}")
  private String routingKeyDonanteInactivo;

  @Value("${tpa.routing-keys.nueva-importacion}")
  private String importacionesRoutingKey;

  @Value("${tpa.routing-keys.entrega-preparada}")
  private String routingKeyEntregaPreparada;

  @Value("${tpa.routing-keys.entrega-inicio-traslado}")
  private String routingKeyEntregaInicioTraslado;

  @Value("${tpa.routing-keys.entrega-exitosa}")
  private String routingKeyEntregaExitosa;

  @Value("${tpa.routing-keys.entrega-fallida}")
  private String routingKeyEntregaFallida;

  @Value("${tpa.routing-keys.credenciales-generadas}")
  private String routingKeyCredencialesGeneradas;

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public TopicExchange tpaExchange() {
    return new TopicExchange(exchangeName, true, false);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public Queue donacionesQueueLogistica() {
    return QueueBuilder.durable(queueLogistica).build();
  }

  @Bean
  public Queue donacionesQueueImportaciones() {
    return QueueBuilder.durable(queueImportaciones).build();
  }

  @Bean
  public Queue donacionesQueueAutenticacion() {
    return QueueBuilder.durable(queueAutenticacion).build();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public Declarables bindingsLogistica(Queue donacionesQueueLogistica, TopicExchange topicExchange) {
    return new Declarables(
        BindingBuilder.bind(donacionesQueueLogistica).to(topicExchange).with(routingKeyEntregaPreparada),
        BindingBuilder.bind(donacionesQueueLogistica).to(topicExchange).with(routingKeyEntregaInicioTraslado),
        BindingBuilder.bind(donacionesQueueLogistica).to(topicExchange).with(routingKeyEntregaExitosa),
        BindingBuilder.bind(donacionesQueueLogistica).to(topicExchange).with(routingKeyEntregaFallida)
    );
  }

  @Bean
  public Declarables bindingsImportaciones(Queue donacionesQueueImportaciones, TopicExchange topicExchange) {
    return new Declarables(
        BindingBuilder.bind(donacionesQueueImportaciones).to(topicExchange).with(importacionesRoutingKey)
    );
  }

  @Bean
  public Declarables bindingsAutenticacion(Queue donacionesQueueAutenticacion, TopicExchange topicExchange) {
    return new Declarables(
        BindingBuilder.bind(donacionesQueueAutenticacion).to(topicExchange).with(routingKeyCredencialesGeneradas)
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
    mappings.put(routingKeyEntregaPreparada, EntregaPreparadaEvent.class);
    mappings.put(routingKeyEntregaInicioTraslado, EntregaTrasladoEvent.class);
    mappings.put(routingKeyEntregaExitosa, EntregaExitosaEvent.class);
    mappings.put(routingKeyEntregaFallida, EntregaFallidaEvent.class);
    mappings.put(routingKeyCredencialesGeneradas, CredencialesGeneradasEvent.class);

    // Eventos SALIENTES
    mappings.put(routingKeyDonanteCreado, DonanteCreadoEvent.class);
    mappings.put(routingKeyDonanteImportado, DonanteImportadoEvent.class);
    mappings.put(routingKeyBeneficiarioCreado, BeneficiarioCreadoEvent.class);
    mappings.put(routingKeyDonacionCreada, DonacionCreadaEvent.class);
    mappings.put(routingKeyDonacionAsignada, DonacionAsignadaEvent.class);
    mappings.put(routingKeyDonacionEntregada, DonacionEntregadaEvent.class);
    mappings.put(routingKeyDonanteInactivo, DonanteInactivoEvent.class);
    mappings.put(importacionesRoutingKey, NuevaImportacionEvent.class);

    return mappings;
  }
}
