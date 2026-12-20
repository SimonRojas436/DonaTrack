package ar.edu.utn.frba.ddsi.logistica.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Destino;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Ubicacion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Entidad de Dominio: DESTINO")
public class DestinoTest {
  private Destino destino;
  private Ubicacion ubicacion;

  @BeforeEach
  void setUp() {
    ubicacion = new Ubicacion(-34.5985, -58.4201, "Av. Corrientes 1234, CABA");
    destino = new Destino("BENEF-123", ubicacion);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Test
  @DisplayName("Debe crear un destino con beneficiario y ubicación válidos")
  void crearDestinoExito() {
    assertEquals("BENEF-123", destino.getBeneficiarioId());
    assertEquals(ubicacion, destino.getUbicacion());
  }

  @Test
  @DisplayName("Debe actualizar atributos utilizando sus setters validados")
  void modificarAtributosConSettersDirectos() {
    Ubicacion nuevaUbicacion = new Ubicacion(-34.6037, -58.3816, "Medrano 951, CABA");
    destino.setBeneficiarioId("BENEF-999");
    destino.setUbicacion(nuevaUbicacion);

    assertEquals("BENEF-999", destino.getBeneficiarioId());
    assertEquals(nuevaUbicacion, destino.getUbicacion());
  }

  @Test
  @DisplayName("Debe fallar si el beneficiarioId está vacío")
  void crearDestinoBeneficiarioInvalido() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Destino("", ubicacion)
    );
  }

  @Test
  @DisplayName("Debe fallar si la ubicación del destino es nula")
  void crearDestinoUbicacionNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Destino("BENEF-123", null)
    );
  }
}
