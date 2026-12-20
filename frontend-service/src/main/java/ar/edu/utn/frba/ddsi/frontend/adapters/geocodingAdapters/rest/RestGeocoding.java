package ar.edu.utn.frba.ddsi.frontend.adapters.geocodingAdapters.rest;

import ar.edu.utn.frba.ddsi.frontend.adapters.geocodingAdapters.GeocodingAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.geocoding.UbicacionSugeridaDTO;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class RestGeocoding implements GeocodingAdapter {
  private static final Duration TIMEOUT = Duration.ofSeconds(5);

  private final WebClient webClient;

  public RestGeocoding() {
    this.webClient = WebClient.builder().build();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private record NominatimResult(
      @JsonProperty("display_name") String displayName,
      @JsonProperty("lat") String lat,
      @JsonProperty("lon") String lon
  ) {
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public List<UbicacionSugeridaDTO> buscarPorDireccion(String direccion) {
    if (direccion == null || direccion.isBlank()) {
      return List.of();
    }

    try {
      NominatimResult[] resultados = webClient
          .get()
          .uri(uriBuilder -> uriBuilder
              .scheme("https")
              .host("nominatim.openstreetmap.org")
              .path("/search")
              .queryParam("format", "json")
              .queryParam("q", direccion)
              .queryParam("countrycodes", "ar")
              .queryParam("limit", 5)
              .build())
          .header("User-Agent", "DonaTrack-UTN-DDS/1.0")
          .header("Accept-Language", "es")
          .retrieve()
          .bodyToMono(NominatimResult[].class)
          .timeout(TIMEOUT)
          .block();

      if (resultados == null) {
        return List.of();
      }

      return Arrays.stream(resultados)
          .map(this::mapearResultado)
          .toList();
    } catch (Exception e) {
      return List.of();
    }
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  private UbicacionSugeridaDTO mapearResultado(NominatimResult resultado) {
    Double latitud = parsearCoordenada(resultado.lat());
    Double longitud = parsearCoordenada(resultado.lon());
    return new UbicacionSugeridaDTO(resultado.displayName(), latitud, longitud);
  }

  private Double parsearCoordenada(String valor) {
    if (valor == null || valor.isBlank()) {
      return null;
    }
    try {
      double coordenada = Double.parseDouble(valor);
      return Math.round(coordenada * 1_000_000.0) / 1_000_000.0;
    } catch (NumberFormatException e) {
      return null;
    }
  }
}
