package ar.edu.utn.frba.ddsi.frontend.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "services")
public class ServicesConfig {
  private String servicioDonacionesUrl;
  private String servicioIncentivosUrl;
  private String servicioLogisticaUrl;
  private String servicioNotificacionesUrl;
  private String servicioAutenticacionUrl;
}
