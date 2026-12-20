package ar.edu.utn.frba.ddsi.frontend.config;

import ar.edu.utn.frba.ddsi.frontend.handlers.TokenRevocationLogoutHandler;
import ar.edu.utn.frba.ddsi.frontend.providers.CustomAuthProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {
  private final CustomAuthProvider customAuthProvider;
  private final TokenRevocationLogoutHandler tokenRevocationLogoutHandler;

  public SecurityConfig(
      CustomAuthProvider customAuthProvider,
      TokenRevocationLogoutHandler tokenRevocationLogoutHandler
  ) {
    this.customAuthProvider = customAuthProvider;
    this.tokenRevocationLogoutHandler = tokenRevocationLogoutHandler;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .authenticationProvider(customAuthProvider)
        .authorizeHttpRequests(auth -> auth
            // Recursos públicos y landing page
            .requestMatchers("/", "/login", "/signin/**", "/informacion-legal", "/css/**", "/js/**", "/images/**", "/error").permitAll()
            .requestMatchers("/actuator/**").permitAll()
            // Todo lo demás requiere estar autenticado (Donante / Beneficiario / Admin)
            .anyRequest().authenticated()
        )
        .formLogin(form -> form
            .loginPage("/login")
            .usernameParameter("email")
            .passwordParameter("password")
            .successHandler((request, response, authentication) -> {
              boolean isAdmin = authentication.getAuthorities().stream()
                  .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMINISTRADOR"));
              response.sendRedirect(isAdmin ? "/dashboard-admin" : "/home");
            })
            .failureHandler((request, response, exception) -> {
              if (exception instanceof AuthenticationServiceException) {
                response.sendRedirect("/login?unavailable");
              } else {
                response.sendRedirect("/login?error");
              }
            })
            .permitAll()
        )
        .logout(logout -> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/login?logout")
            .addLogoutHandler(tokenRevocationLogoutHandler)
            .permitAll()
        );

    return http.build();
  }
}