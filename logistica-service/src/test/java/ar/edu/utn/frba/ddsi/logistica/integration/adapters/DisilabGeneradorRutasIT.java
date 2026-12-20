package ar.edu.utn.frba.ddsi.logistica.integration.adapters;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.header;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withServerError;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import ar.edu.utn.frba.ddsi.logistica.adapters.impl.disilabGeneradorRutas.DisilabGeneradorRutas;
import ar.edu.utn.frba.ddsi.logistica.exceptions.IntegrationException;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Destino;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Ubicacion;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

@SpringBootTest
@TestPropertySource(properties = {
    "disilab.api.base-url=http://localhost:8083",
    "disilab.api.api-key=test-key-123",
    "disilab.warehouse.latitude=-34.5985",
    "disilab.warehouse.longitude=-58.4201",
    "disilab.warehouse.address=Av. Corrientes 1234"
})
@DisplayName("Test de Integración Real: DisilabGeneradorRutas <-> Contexto Spring Boot")
class DisilabGeneradorRutasIT {

  @Autowired
  private DisilabGeneradorRutas disilabGeneradorRutas;

  @Autowired
  private RestTemplate restTemplate;

  private MockRestServiceServer mockRestServiceServer;

  private Entrega entrega;

  private Camion camion;

  @BeforeEach
  void setUp() {
    mockRestServiceServer = MockRestServiceServer.bindTo(restTemplate).build();

    Ubicacion ubicacion = new Ubicacion(-34.5985, -58.4201, "Av. Corrientes 1234, CABA");
    Destino destino = new Destino("BENEF-001", ubicacion);
    entrega = new Entrega("DON-001", "DONANTE-001", destino, 500.0, 5.0);
    camion = new Camion("AB123CD", 1500.0, 12.0, 2.5);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Test
  @DisplayName("Debe ejecutar el flujo Spring real, MapStruct y serialización JSON enviando el Bearer Token")
  void solicitarPlanificacionFlujoCompletoExito() {
    mockRestServiceServer.expect(requestTo("http://localhost:8083/api/v1/plan-route"))
        .andExpect(method(HttpMethod.POST))
        .andExpect(header(HttpHeaders.AUTHORIZATION, "Bearer test-key-123"))
        .andExpect(header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE))
        .andRespond(withSuccess(
            "{\"requestId\":\"REQ-001\",\"status\":\"SUCCESS\"}",
            MediaType.APPLICATION_JSON
        ));

    assertDoesNotThrow(() ->
        disilabGeneradorRutas.solicitarPlanificacion("REQ-001", List.of(entrega), List.of(camion))
    );

    mockRestServiceServer.verify();
  }

  @Test
  @DisplayName("Debe procesar la excepción de integración cuando la API responde HTTP 500")
  void solicitarPlanificacionErrorServidor() {
    mockRestServiceServer.expect(requestTo("http://localhost:8083/api/v1/plan-route"))
        .andRespond(withServerError());

    assertThrows(
        IntegrationException.class,
        () -> disilabGeneradorRutas.solicitarPlanificacion("REQ-001", List.of(entrega), List.of(camion))
    );

    mockRestServiceServer.verify();
  }

  @Test
  @DisplayName("Debe lanzar IntegrationException cuando la respuesta de DisiLab tiene cuerpo nulo")
  void solicitarPlanificacionCuerpoNulo() {
    mockRestServiceServer.expect(requestTo("http://localhost:8083/api/v1/plan-route"))
        .andRespond(withSuccess());

    assertThrows(
        IntegrationException.class,
        () -> disilabGeneradorRutas.solicitarPlanificacion("REQ-001", List.of(entrega), List.of(camion))
    );

    mockRestServiceServer.verify();
  }

  @Test
  @DisplayName("Debe lanzar IntegrationException cuando la respuesta de DisiLab contiene status FAILED")
  void solicitarPlanificacionStatusFailed() {
    mockRestServiceServer.expect(requestTo("http://localhost:8083/api/v1/plan-route"))
        .andRespond(withSuccess(
            "{\"requestId\":\"REQ-001\",\"status\":\"FAILED\"}",
            MediaType.APPLICATION_JSON
        ));

    assertThrows(
        IntegrationException.class,
        () -> disilabGeneradorRutas.solicitarPlanificacion("REQ-001", List.of(entrega), List.of(camion))
    );

    mockRestServiceServer.verify();
  }
}