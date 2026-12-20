package ar.edu.utn.frba.ddsi.logistica.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Ubicacion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Entidad de Dominio: UBICACIÓN")
public class UbicacionTest {
  private Ubicacion ubicacion;

  @BeforeEach
  void setUp() {
    ubicacion = new Ubicacion(-34.5985, -58.4201, "Av. Corrientes 1234, CABA");
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Test
  @DisplayName("Debe crear una ubicación con coordenadas y dirección válidas")
  void crearUbicacionExito() {
    assertEquals(-34.5985, ubicacion.getLatitud());
    assertEquals(-58.4201, ubicacion.getLongitud());
    assertEquals("Av. Corrientes 1234, CABA", ubicacion.getDireccion());
  }

  @Test
  @DisplayName("Debe actualizar atributos utilizando sus setters validados")
  void modificarAtributosConSettersDirectos() {
    ubicacion.setLatitud(-34.6037);
    ubicacion.setLongitud(-58.3816);
    ubicacion.setDireccion("Medrano 951, CABA");

    assertEquals(-34.6037, ubicacion.getLatitud());
    assertEquals(-58.3816, ubicacion.getLongitud());
    assertEquals("Medrano 951, CABA", ubicacion.getDireccion());
  }

  @Test
  @DisplayName("Debe fallar si la latitud es menor a -90 grados")
  void crearUbicacionLatitudInvalidaInferior() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Ubicacion(-91.0, -58.4201, "Av. Corrientes 1234, CABA")
    );
  }

  @Test
  @DisplayName("Debe fallar si la latitud es mayor a 90 grados")
  void crearUbicacionLatitudInvalidaSuperior() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Ubicacion(91.0, -58.4201, "Av. Corrientes 1234, CABA")
    );
  }

  @Test
  @DisplayName("Debe fallar si la longitud es menor a -180 grados")
  void crearUbicacionLongitudInvalidaInferior() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Ubicacion(-34.5985, -181.0, "Av. Corrientes 1234, CABA")
    );
  }

  @Test
  @DisplayName("Debe fallar si la longitud es mayor a 180 grados")
  void crearUbicacionLongitudInvalidaSuperior() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Ubicacion(-34.5985, 181.0, "Av. Corrientes 1234, CABA")
    );
  }

  @Test
  @DisplayName("Debe fallar si la dirección está vacía")
  void crearUbicacionDireccionInvalida() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Ubicacion(-34.5985, -58.4201, "")
    );
  }
}
