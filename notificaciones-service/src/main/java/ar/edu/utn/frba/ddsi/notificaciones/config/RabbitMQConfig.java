package ar.edu.utn.frba.ddsi.notificaciones.config;

import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.BeneficiarioCreadoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.CategoriaCambioEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.CredencialesGeneradasEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.DonacionAsignadaEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.DonanteCreadoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.DonanteInactivoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.EntregaExitosaEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.EntregaFallidaEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.EntregaTrasladoEvent;
import ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes.MisionCumplidaEvent;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.util.HashMap;
import java.util.Map;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Declarables;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.support.converter.DefaultClassMapper;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;

@Configuration
@EnableRabbit
public class RabbitMQConfig {

  @Value("${tpa.exchange.name}")
  private String exchangeName;

  @Value("${tpa.notificaciones.queues.donaciones}")
  private String queueDonaciones;

  @Value("${tpa.notificaciones.queues.incentivos}")
  private String queueIncentivos;

  @Value("${tpa.notificaciones.queues.logistica}")
  private String queueLogistica;

  @Value("${tpa.notificaciones.queues.autenticacion}")
  private String queueAutenticacion;

  @Value("${tpa.routing-keys.donante-creado}")
  private String routingKeyDonanteCreado;

  @Value("${tpa.routing-keys.beneficiario-creado}")
  private String routingKeyBeneficiarioCreado;

  @Value("${tpa.routing-keys.donacion-asignada}")
  private String routingKeyDonacionAsignada;

  @Value("${tpa.routing-keys.donante-inactivo}")
  private String routingKeyDonanteInactivo;

  @Value("${tpa.routing-keys.mision-cumplida}")
  private String routingKeyMisionCumplida;

  @Value("${tpa.routing-keys.categoria-cambio}")
  private String routingKeyCategoriaCambio;

  @Value("${tpa.routing-keys.entrega-inicio-traslado}")
  private String routingKeyEntregaInicioTraslado;

  @Value("${tpa.routing-keys.entrega-exitosa}")
  private String routingKeyEntregaExitosa;

  @Value("${tpa.routing-keys.entrega-fallida}")
  private String routingKeyEntregaFallida;

  @Value("${tpa.routing-keys.usuario-credenciales-generadas}")
  private String routingKeyUsuarioCredencialesGeneradas;

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public TopicExchange tpaExchange() {
    return new TopicExchange(exchangeName, true, false);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public Queue notificacionesQueueDonaciones() { return QueueBuilder.durable(queueDonaciones).build(); }

  @Bean
  public Queue notificacionesQueueIncentivos() { return QueueBuilder.durable(queueIncentivos).build(); }

  @Bean
  public Queue notificacionesQueueLogistica() { return QueueBuilder.durable(queueLogistica).build(); }

  @Bean
  public Queue notificacionesQueueAutenticacion() { return QueueBuilder.durable(queueAutenticacion).build(); }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public Declarables bindingsDonaciones(Queue notificacionesQueueDonaciones, TopicExchange tpaExchange) {
    return new Declarables(
        BindingBuilder.bind(notificacionesQueueDonaciones).to(tpaExchange).with(routingKeyDonanteCreado),
        BindingBuilder.bind(notificacionesQueueDonaciones).to(tpaExchange).with(routingKeyBeneficiarioCreado),
        BindingBuilder.bind(notificacionesQueueDonaciones).to(tpaExchange).with(routingKeyDonacionAsignada),
        BindingBuilder.bind(notificacionesQueueDonaciones).to(tpaExchange).with(routingKeyDonanteInactivo)
    );
  }

  @Bean
  public Declarables bindingsIncentivos(Queue notificacionesQueueIncentivos, TopicExchange tpaExchange) {
    return new Declarables(
        BindingBuilder.bind(notificacionesQueueIncentivos).to(tpaExchange).with(routingKeyMisionCumplida),
        BindingBuilder.bind(notificacionesQueueIncentivos).to(tpaExchange).with(routingKeyCategoriaCambio)
    );
  }

  @Bean
  public Declarables bindingsLogistica(Queue notificacionesQueueLogistica, TopicExchange tpaExchange) {
    return new Declarables(
        BindingBuilder.bind(notificacionesQueueLogistica).to(tpaExchange).with(routingKeyEntregaInicioTraslado),
        BindingBuilder.bind(notificacionesQueueLogistica).to(tpaExchange).with(routingKeyEntregaExitosa),
        BindingBuilder.bind(notificacionesQueueLogistica).to(tpaExchange).with(routingKeyEntregaFallida)
    );
  }

  @Bean
  public Declarables bindingAutenticacion(Queue notificacionesQueueAutenticacion, TopicExchange tpaExchange) {
    return new Declarables(
      BindingBuilder.bind(notificacionesQueueAutenticacion).to(tpaExchange).with(routingKeyUsuarioCredencialesGeneradas)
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
    mappings.put(routingKeyBeneficiarioCreado, BeneficiarioCreadoEvent.class);
    mappings.put(routingKeyDonacionAsignada, DonacionAsignadaEvent.class);
    mappings.put(routingKeyDonanteInactivo, DonanteInactivoEvent.class);
    mappings.put(routingKeyMisionCumplida, MisionCumplidaEvent.class);
    mappings.put(routingKeyCategoriaCambio, CategoriaCambioEvent.class);
    mappings.put(routingKeyEntregaInicioTraslado, EntregaTrasladoEvent.class);
    mappings.put(routingKeyEntregaExitosa, EntregaExitosaEvent.class);
    mappings.put(routingKeyEntregaFallida, EntregaFallidaEvent.class);
    mappings.put(routingKeyUsuarioCredencialesGeneradas, CredencialesGeneradasEvent.class);

    return mappings;
  }
}