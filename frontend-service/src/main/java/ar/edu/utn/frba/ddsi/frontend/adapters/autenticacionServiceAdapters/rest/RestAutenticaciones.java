package ar.edu.utn.frba.ddsi.frontend.adapters.autenticacionServiceAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.autenticacionServiceAdapters.AutenticacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.config.ServicesConfig;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.AutenticacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.ChangePasswordDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.LoginDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.RefreshTokenDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.RegisterDTO;
import ar.edu.utn.frba.ddsi.frontend.exceptions.ServiceNotAvailableException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
@Profile({"dev", "prod"})
public class RestAutenticaciones implements AutenticacionesAdapter {
  private final WebClient webClient;
  private final ServicesConfig servicesConfig;
  private final ObjectMapper objectMapper;

  public RestAutenticaciones(
      ServicesConfig servicesConfig
  ) {
    this.webClient = WebClient.builder().build();
    this.servicesConfig = servicesConfig;
    this.objectMapper = new ObjectMapper();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private String getBaseUrl() {
    return servicesConfig.getServicioAutenticacionUrl();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public AutenticacionDTO login(LoginDTO dto) {
    try {
      AutenticacionDTO response = webClient.post()
          .uri(getBaseUrl() + "/autenticaciones/login")
          .contentType(MediaType.APPLICATION_JSON)
          .bodyValue(dto)
          .retrieve()
          .bodyToMono(AutenticacionDTO.class)
          .block();
      if (response == null || response.accessToken() == null) {
        throw new BadCredentialsException("Respuesta inválida del servidor de autenticación");
      }
      return response;
    } catch (WebClientResponseException e) {
      if (e.getStatusCode().is4xxClientError()) {
        throw new BadCredentialsException("Correo o contraseña incorrectos.");
      }
      throw new AuthenticationServiceException("El servicio de autenticación no está disponible en este momento.");
    } catch (Exception e) {
      throw new AuthenticationServiceException("El servicio de autenticación no está disponible en este momento.");
    }
  }

  @Override
  public AutenticacionDTO register(RegisterDTO dto) {
    try {
      AutenticacionDTO response = webClient.post()
          .uri(getBaseUrl() + "/autenticaciones/register")
          .contentType(MediaType.APPLICATION_JSON)
          .bodyValue(dto)
          .retrieve()
          .bodyToMono(AutenticacionDTO.class)
          .block();
      if (response == null || response.accessToken() == null) {
        throw new IllegalArgumentException("Respuesta inválida del servidor");
      }
      return response;
    } catch (WebClientResponseException e) {
      if (e.getStatusCode().is5xxServerError()) {
        throw new ServiceNotAvailableException("El servicio de autenticación no está disponible en este momento.", e);
      }
      throw new IllegalArgumentException("No se pudo completar el registro: " + e.getResponseBodyAsString());
    } catch (Exception e) {
      throw new ServiceNotAvailableException("El servicio de autenticación no está disponible en este momento.", e);
    }
  }

  @Override
  public void logout(RefreshTokenDTO dto) {
    try {
      webClient.post()
          .uri(getBaseUrl() + "/autenticaciones/logout")
          .contentType(MediaType.APPLICATION_JSON)
          .bodyValue(dto)
          .retrieve()
          .bodyToMono(Void.class)
          .block();
    } catch (Exception e) {
      System.out.println("⚠️ No se pudo notificar la invalidez del refresh token al backend de autenticación: " + e.getMessage());
    }
  }

  @Override
  public void changePassword(ChangePasswordDTO dto) {
    try {
      webClient.post()
          .uri(getBaseUrl() + "/autenticaciones/change-password")
          .contentType(MediaType.APPLICATION_JSON)
          .bodyValue(dto)
          .retrieve()
          .bodyToMono(Void.class)
          .block();
    } catch (WebClientResponseException e) {
      if (e.getStatusCode().is4xxClientError()) {
        String responseBody = e.getResponseBodyAsString();
        String errorMessage = "La contraseña actual es incorrecta";
        if (responseBody != null && !responseBody.isEmpty()) {
          try {
            JsonNode jsonNode = objectMapper.readTree(responseBody);
            String message = jsonNode.path("message").asText();
            if (message != null && !message.isEmpty() && !message.equals("null")) {
              errorMessage = message;
              // Remover el prefijo del campo si existe (ej: "newPassword: ")
              if (errorMessage.contains(": ")) {
                errorMessage = errorMessage.substring(errorMessage.indexOf(": ") + 2);
              }
            }
          } catch (Exception parseException) {
            // Si no se puede parsear el JSON, usar el mensaje por defecto
          }
        }
        throw new BadCredentialsException(errorMessage);
      }
      throw new AuthenticationServiceException("El servicio de autenticación no está disponible en este momento.");
    } catch (Exception e) {
      throw new AuthenticationServiceException("El servicio de autenticación no está disponible en este momento.");
    }
  }
}
