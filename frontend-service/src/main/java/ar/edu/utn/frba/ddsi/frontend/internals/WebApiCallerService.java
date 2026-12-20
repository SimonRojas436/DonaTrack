package ar.edu.utn.frba.ddsi.frontend.internals;

import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.AutenticacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.autenticaciones.RefreshTokenDTO;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
public class WebApiCallerService {
  private final WebClient webClient;
  private final String authServiceUrl;

  public WebApiCallerService(
      @Value("${services.servicio-autenticacion-url}") String authServiceUrl
  ) {
    this.webClient = WebClient.builder().build();
    this.authServiceUrl = authServiceUrl;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  /**
   * Ejecuta una llamada HTTP POST
   */
  public <T> T post(String url, Object body, Class<T> responseType) {
    return executeWithTokenRetry(accessToken ->
        webClient
            .post()
            .uri(url)
            .header("Authorization", "Bearer " + accessToken)
            .bodyValue(body)
            .retrieve()
            .bodyToMono(responseType)
            .block()
    );
  }

  /**
   * Ejecuta una llamada HTTP POST sin cuerpo o con respuesta vacía (Void)
   */
  public void postVoid(String url, Object body) {
    executeWithTokenRetry(accessToken -> {
      var spec = webClient
          .post()
          .uri(url)
          .header("Authorization", "Bearer " + accessToken);

      if (body != null) { spec.bodyValue(body); }

      spec
          .retrieve()
          .bodyToMono(Void.class)
          .block();

      return null;
    });
  }

  /**
   * Ejecuta una llamada HTTP POST enviando un archivo multipart
   */
  public <T> T postMultipart(String url, String paramName, MultipartFile file, Class<T> responseType) {
    return executeWithTokenRetry(accessToken -> {
      try {
        MultipartBodyBuilder builder = new MultipartBodyBuilder();

        builder.part(paramName, new org.springframework.core.io.ByteArrayResource(file.getBytes()) {
          @Override
          public String getFilename() {
            return file.getOriginalFilename();
          }
        })
        .contentType(MediaType.parseMediaType(
            file.getContentType() != null ? file.getContentType() : "text/csv"
        ));

        return webClient
            .post()
            .uri(url)
            .header("Authorization", "Bearer " + accessToken)
            .contentType(MediaType.MULTIPART_FORM_DATA)
            .body(BodyInserters.fromMultipartData(builder.build()))
            .retrieve()
            .bodyToMono(responseType)
            .block();
      } catch (Exception e) {
        throw new RuntimeException("Error al leer el archivo para subida: " + e.getMessage(), e);
      }
    });
  }

  /**
   * Ejecuta una llamada HTTP GET
   */
  public <T> T get(String url, Class<T> responseType) {
    return executeWithTokenRetry(accessToken ->
        webClient
            .get()
            .uri(url)
            .header("Authorization", "Bearer " + accessToken)
            .retrieve()
            .bodyToMono(responseType)
            .block()
    );
  }

  /**
   * Ejecuta una llamada HTTP GET que retorna una lista
   */
  public <T> List<T> getList(String url, Class<T> responseType) {
    return executeWithTokenRetry(accessToken ->
        webClient
            .get()
            .uri(url)
            .header("Authorization", "Bearer " + accessToken)
            .retrieve()
            .bodyToFlux(responseType)
            .collectList()
            .block()
    );
  }

  /**
   * Ejecuta una llamada HTTP PUT
   */
  public <T> T put(String url, Object body, Class<T> responseType) {
    return executeWithTokenRetry(accessToken ->
        webClient
            .put()
            .uri(url)
            .header("Authorization", "Bearer " + accessToken)
            .bodyValue(body)
            .retrieve()
            .bodyToMono(responseType)
            .block()
    );
  }

  /**
   * Ejecuta una llamada HTTP DELETE
   */
  public void delete(String url) {
    executeWithTokenRetry(accessToken -> {
      webClient
          .delete()
          .uri(url)
          .header("Authorization", "Bearer " + accessToken)
          .retrieve()
          .bodyToMono(Void.class)
          .block();
      return null;
    });
  }

  /**
   * Ejecuta una llamada HTTP GET sin autenticación (para endpoints públicos)
   */
  public <T> T getWithoutAuth(String url, Class<T> responseType) {
    return webClient
        .get()
        .uri(url)
        .retrieve()
        .bodyToMono(responseType)
        .block();
  }

  /**
   * Ejecuta una llamada HTTP GET que retorna una lista sin autenticación (para endpoints públicos)
   */
  public <T> List<T> getListWithoutAuth(String url, Class<T> responseType) {
    return webClient
        .get()
        .uri(url)
        .retrieve()
        .bodyToFlux(responseType)
        .collectList()
        .block();
  }

  /**
   * Interfaz funcional para ejecutar llamadas al API con token
   */
  @FunctionalInterface
  public interface ApiCall<T> {
    T execute(String accessToken) throws Exception;
  }

  /**
   * Ejecuta una llamada a la API con manejo automático de refresh token
   * @param apiCall función que ejecuta la llamada a la API
   * @return resultado de la llamada al API
   */
  public <T> T executeWithTokenRetry(ApiCall<T> apiCall) {
    String accessToken = getAccessTokenFromSession();
    String refreshToken = getRefreshTokenFromSession();
    if (accessToken == null) {
      throw new RuntimeException("No hay token de acceso disponible");
    }

    try {
      // Primer intento con el token actual
      return apiCall.execute(accessToken);
    } catch (WebClientResponseException e) {
      System.out.println("Error WebClientResponseException: " + e.getStatusCode());
      System.out.println("Response body: " + e.getResponseBodyAsString());
      if ((e.getStatusCode() == HttpStatus.UNAUTHORIZED || e.getStatusCode() == HttpStatus.FORBIDDEN) && refreshToken != null) {
        try {
          // Token expirado, intentar refresh
          AutenticacionDTO newTokens = refreshToken(refreshToken);

          // Segundo intento con el nuevo token
          return apiCall.execute(newTokens.accessToken());
        } catch (Exception refreshError) {
          throw new RuntimeException("Error al refrescar token y reintentar: " + refreshError.getMessage(), refreshError);
        }
      }
      /*if(e.getStatusCode() == HttpStatus.NOT_FOUND){
        throw new NotFoundException(e.getMessage());
      }*/
      throw new RuntimeException(e.getResponseBodyAsString(), e);
    } catch (Exception e) {
      throw new RuntimeException("Error de conexión con el servicio: " + e.getMessage(), e);
    }
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  /**
   * Refresca el access token usando el refresh token
   */
  private AutenticacionDTO refreshToken(String refreshToken) {
    try {
      RefreshTokenDTO refreshTokenDTO = new RefreshTokenDTO(refreshToken);

      AutenticacionDTO autenticacionDTO = webClient.post()
          .uri(authServiceUrl + "/autenticaciones" + "/refresh-token")
          .bodyValue(refreshTokenDTO)
          .retrieve()
          .bodyToMono(AutenticacionDTO.class)
          .block();

      if (autenticacionDTO != null) {
        updateTokensInSession(autenticacionDTO.accessToken(), autenticacionDTO.refreshToken());
      }
      return autenticacionDTO;
    } catch (Exception e) {
      throw new RuntimeException("Error al refrescar token de autenticación: " + e.getMessage(), e);
    }
  }

  /**
   * Obtiene el access token de la sesión
   */
  private String getAccessTokenFromSession() {
    ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
    HttpServletRequest request = attributes.getRequest();
    return (String) request.getSession().getAttribute("accessToken");
  }

  /**
   * Obtiene el refresh token de la sesión
   */
  private String getRefreshTokenFromSession() {
    ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
    HttpServletRequest request = attributes.getRequest();
    return (String) request.getSession().getAttribute("refreshToken");
  }

  /**
   * Actualiza los tokens en la sesión
   */
  private void updateTokensInSession(String accessToken, String refreshToken) {
    ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
    HttpServletRequest request = attributes.getRequest();
    request.getSession().setAttribute("accessToken", accessToken);
    request.getSession().setAttribute("refreshToken", refreshToken);
  }
}
