package ar.edu.utn.frba.ddsi.gateway.config;

import ar.edu.utn.frba.ddsi.gateway.filters.JwtAuthenticationWebFilter;
import ar.edu.utn.frba.ddsi.gateway.utils.JwtClaimsReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.authentication.HttpStatusServerEntryPoint;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {
  private final JwtClaimsReader jwtClaimsReader;

  public SecurityConfig(
      JwtClaimsReader jwtClaimsReader
  ) {
    this.jwtClaimsReader = jwtClaimsReader;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
    return http
        .csrf(ServerHttpSecurity.CsrfSpec::disable)
        .httpBasic(ServerHttpSecurity.HttpBasicSpec::disable)
        .formLogin(ServerHttpSecurity.FormLoginSpec::disable)
        .exceptionHandling(ex -> ex
            .authenticationEntryPoint(new HttpStatusServerEntryPoint(HttpStatus.UNAUTHORIZED))
        )
        .authorizeExchange(exchanges -> exchanges
            .pathMatchers(HttpMethod.OPTIONS).permitAll()

            // Autenticación (login, register, refresh-token, logout)
            .pathMatchers("/servicio-autenticacion/**").permitAll()

            // Donaciones (rutas públicas)
            .pathMatchers("/servicio-donaciones/catalogos/**").permitAll()
            .pathMatchers(HttpMethod.GET, "/servicio-donaciones/archivos/ver/**").permitAll()
            .pathMatchers(HttpMethod.GET, "/servicio-donaciones/donaciones-segmentadas/entradas/recientes").permitAll()
            .pathMatchers(HttpMethod.GET, "/servicio-donaciones/beneficiarios/*").permitAll()
            .pathMatchers("/graphiql/**").permitAll()
            // Notificaciones (rutas públicas)
            .pathMatchers("/servicio-notificaciones/catalogos/**").permitAll()

            // Incentivos (rutas públicas)
            .pathMatchers("/servicio-incentivos/catalogos/**").permitAll()

            // Logística (rutas públicas y webhook externo)
            .pathMatchers("/servicio-logistica/catalogos/**").permitAll()
            .pathMatchers(HttpMethod.GET, "/servicio-logistica/entregas/entregadas").permitAll()
            .pathMatchers("/servicio-logistica/callbacks/**").permitAll()

            // Monitoreo, Swagger y recursos generales
            .pathMatchers(
                "/favicon.ico", 
                "/actuator/**",
                "/v3/api-docs/**",
                "/swagger-ui/**"
            ).permitAll()

            // Cualquier otro endpoint requiere JWT válido
            .anyExchange().authenticated()
        )
        .addFilterAt(
            new JwtAuthenticationWebFilter(jwtClaimsReader),
            SecurityWebFiltersOrder.AUTHENTICATION
        )
        .build();
  }
}
