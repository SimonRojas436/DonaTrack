package ar.edu.utn.frba.ddsi.logistica.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Entidad de Dominio: CAMIÓN")
public class CamionTest {
  private Camion camion;

  @BeforeEach
  void setUp() {
    camion = new Camion("AB123CD", 1500.0, 12.0, 2.5);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/
  @Test
  @DisplayName("Debe crear un camión con sus valores por defecto e invalidados")
  void crearCamionExito() {
    assertNull(camion.getId());
    assertEquals("AB123CD", camion.getPatente());
    assertEquals(1500.0, camion.getCapacidadCargaKg());
    assertEquals(12.0, camion.getCapacidadVolumenM3());
    assertEquals(2.5, camion.getAlturaM());
    assertTrue(camion.isDisponible());
    assertFalse(camion.isEliminado());
    assertNull(camion.getLatitudActual());
    assertNull(camion.getLongitudActual());
    assertNull(camion.getFechaUltimaActualizacion());
  }

  @Test
  @DisplayName("Debe fallar al intentar crear un camión con patente vacía")
  void crearCamionPatenteInvalida() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Camion("", 1500.0, 12.0, 2.5)
    );
  }

  @Test
  @DisplayName("Debe fallar al intentar crear un camión con capacidad de carga <= 0")
  void crearCamionCapacidadCargaInvalida() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Camion("AB123CD", 0.0, 12.0, 2.5)
    );
  }

  @Test
  @DisplayName("Debe fallar al intentar crear un camión con volumen <= 0")
  void crearCamionVolumenInvalido() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Camion("AB123CD", 1500.0, -1.0, 2.5)
    );
  }

  @Test
  @DisplayName("Debe fallar al intentar crear un camión con altura <= 0")
  void crearCamionAlturaInvalida() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Camion("AB123CD", 1500.0, 12.0, 0.0)
    );
  }

  @Test
  @DisplayName("Debe actualizar los atributos mediante sus setters validados")
  void modificarAtributosConSettersDirectos() {
    camion.setPatente("CD567EF");
    camion.setCapacidadCargaKg(2000.0);
    camion.setCapacidadVolumenM3(15.0);
    camion.setAlturaM(3.0);

    assertEquals("CD567EF", camion.getPatente());
    assertEquals(2000.0, camion.getCapacidadCargaKg());
    assertEquals(15.0, camion.getCapacidadVolumenM3());
    assertEquals(3.0, camion.getAlturaM());
  }

  @Test
  @DisplayName("Debe cambiar la disponibilidad a no disponible")
  void marcarComoNoDisponible() {
    camion.marcarComoNoDisponible();
    assertFalse(camion.isDisponible());
  }

  @Test
  @DisplayName("Debe marcar como disponible y resetear la ubicación GPS")
  void marcarComoDisponibleReseteaUbicacion() {
    LocalDateTime ahora = LocalDateTime.now();
    camion.actualizarUbicacion(-34.6037, -58.3816, ahora);
    camion.marcarComoNoDisponible();

    camion.marcarComoDisponible();

    assertTrue(camion.isDisponible());
    assertNull(camion.getLatitudActual());
    assertNull(camion.getLongitudActual());
    assertNull(camion.getFechaUltimaActualizacion());
  }

  @Test
  @DisplayName("Debe aplicar baja lógica al camión")
  void eliminarCamion() {
    camion.eliminar();
    assertTrue(camion.isEliminado());
  }

  @Test
  @DisplayName("Debe actualizar la posición GPS con coordenadas y timestamp válidos")
  void actualizarUbicacionExito() {
    LocalDateTime ahora = LocalDateTime.now();
    camion.actualizarUbicacion(-34.5985, -58.4201, ahora);

    assertEquals(-34.5985, camion.getLatitudActual());
    assertEquals(-58.4201, camion.getLongitudActual());
    assertEquals(ahora, camion.getFechaUltimaActualizacion());
  }

  @Test
  @DisplayName("Debe actualizar la posición GPS cuando el timestamp es posterior")
  void actualizarUbicacionTimestampPosteriorActualiza() {
    LocalDateTime ahora = LocalDateTime.now();
    LocalDateTime futuro = ahora.plusMinutes(10);

    camion.actualizarUbicacion(-34.5985, -58.4201, ahora);
    camion.actualizarUbicacion(-35.0000, -59.0000, futuro);

    assertEquals(-35.0000, camion.getLatitudActual());
    assertEquals(-59.0000, camion.getLongitudActual());
    assertEquals(futuro, camion.getFechaUltimaActualizacion());
  }

  @Test
  @DisplayName("Debe ignorar el reporte GPS cuando el timestamp es anterior al registrado")
  void actualizarUbicacionIgnoraTimestampAnterior() {
    LocalDateTime ahora = LocalDateTime.now();
    LocalDateTime pasado = ahora.minusMinutes(10);

    camion.actualizarUbicacion(-34.5985, -58.4201, ahora);
    camion.actualizarUbicacion(-35.0000, -59.0000, pasado);

    assertEquals(-34.5985, camion.getLatitudActual());
    assertEquals(-58.4201, camion.getLongitudActual());
    assertEquals(ahora, camion.getFechaUltimaActualizacion());
  }

  @Test
  @DisplayName("Debe fallar al actualizar ubicación si el timestamp es nulo")
  void actualizarUbicacionTimestampNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> camion.actualizarUbicacion(-34.5985, -58.4201, null)
    );
  }

  @Test
  @DisplayName("Debe fallar si la latitud es menor a -90 grados")
  void actualizarUbicacionLatitudInvalidaInferior() {
    LocalDateTime ahora = LocalDateTime.now();
    assertThrows(
        IllegalArgumentException.class,
        () -> camion.actualizarUbicacion(-95.0, -58.4201, ahora)
    );
  }

  @Test
  @DisplayName("Debe fallar si la latitud es mayor a 90 grados")
  void actualizarUbicacionLatitudInvalidaSuperior() {
    LocalDateTime ahora = LocalDateTime.now();
    assertThrows(
        IllegalArgumentException.class,
        () -> camion.actualizarUbicacion(95.0, -58.4201, ahora)
    );
  }

  @Test
  @DisplayName("Debe fallar si la longitud es menor a -180 grados")
  void actualizarUbicacionLongitudInvalidaInferior() {
    LocalDateTime ahora = LocalDateTime.now();
    assertThrows(
        IllegalArgumentException.class,
        () -> camion.actualizarUbicacion(-34.5985, -190.0, ahora)
    );
  }

  @Test
  @DisplayName("Debe fallar si la longitud es mayor a 180 grados")
  void actualizarUbicacionLongitudInvalidaSuperior() {
    LocalDateTime ahora = LocalDateTime.now();
    assertThrows(
        IllegalArgumentException.class,
        () -> camion.actualizarUbicacion(-34.5985, 190.0, ahora)
    );
  }
}