package ar.edu.utn.frba.ddsi.logistica.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Destino;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Ubicacion;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Parada;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Ruta;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Entidad de Dominio: RUTA")
public class RutaTest {
  private Ruta ruta;
  private Camion camion;
  private List<Parada> paradas;
  private LocalDateTime fechaInicio;
  private LocalDateTime fechaFin;

  @BeforeEach
  void setUp() {
    camion = new Camion("AB123CD", 1500.0, 12.0, 2.5);
    Ubicacion ubicacion = new Ubicacion(-34.5985, -58.4201, "Av. Corrientes 1234, CABA");
    Destino destino = new Destino("BENEF-001", ubicacion);
    Entrega entrega = new Entrega("DON-001", "DONANTE-001", destino, 500.0, 5.0);

    fechaInicio = LocalDateTime.now().plusHours(1);
    fechaFin = fechaInicio.plusHours(3);

    Parada parada = new Parada(1, entrega, fechaInicio.plusHours(1));
    paradas = List.of(parada);

    ruta = new Ruta(camion, 45.5, 90, fechaInicio, fechaFin, paradas);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Test
  @DisplayName("Debe crear una ruta con sus valores por defecto e iniciales válidos")
  void crearRutaExito() {
    assertNull(ruta.getId());
    assertEquals(camion, ruta.getCamion());
    assertEquals(45.5, ruta.getDistanciaTotalKm());
    assertEquals(90, ruta.getDuracionTotalMin());
    assertEquals(fechaInicio, ruta.getFechaInicioEstimada());
    assertEquals(fechaFin, ruta.getFechaFinEstimada());
    assertEquals(paradas, ruta.getParadas());
  }

  @Test
  @DisplayName("Debe asignar y validar el ID de la ruta")
  void setIdExito() {
    ruta.setId("RUTA-123");
    assertEquals("RUTA-123", ruta.getId());
  }

  @Test
  @DisplayName("Debe fallar al asignar un ID vacío o nulo")
  void setIdInvalido() {
    assertThrows(
        IllegalArgumentException.class,
        () -> ruta.setId("")
    );
  }

  @Test
  @DisplayName("Debe modificar atributos utilizando sus setters validados")
  void modificarAtributosConSettersDirectos() {
    Camion nuevoCamion = new Camion("CD567EF", 2000.0, 15.0, 3.0);
    ruta.setCamion(nuevoCamion);
    ruta.setDistanciaTotalKm(60.0);
    ruta.setDuracionTotalMin(120);

    assertEquals(nuevoCamion, ruta.getCamion());
    assertEquals(60.0, ruta.getDistanciaTotalKm());
    assertEquals(120, ruta.getDuracionTotalMin());
  }

  @Test
  @DisplayName("Debe fallar al crear una ruta con camión nulo")
  void crearRutaCamionNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Ruta(null, 45.5, 90, fechaInicio, fechaFin, paradas)
    );
  }

  @Test
  @DisplayName("Debe fallar al crear una ruta con distancia <= 0")
  void crearRutaDistanciaInvalida() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Ruta(camion, 0.0, 90, fechaInicio, fechaFin, paradas)
    );
  }

  @Test
  @DisplayName("Debe fallar al crear una ruta con duración <= 0")
  void crearRutaDuracionInvalida() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Ruta(camion, 45.5, -10, fechaInicio, fechaFin, paradas)
    );
  }

  @Test
  @DisplayName("Debe fallar al crear una ruta con fecha de inicio nula")
  void crearRutaFechaInicioNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Ruta(camion, 45.5, 90, null, fechaFin, paradas)
    );
  }

  @Test
  @DisplayName("Debe fallar al crear una ruta con fecha de fin nula")
  void crearRutaFechaFinNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Ruta(camion, 45.5, 90, fechaInicio, null, paradas)
    );
  }

  @Test
  @DisplayName("Debe fallar si la fecha de fin es anterior a la fecha de inicio")
  void crearRutaFechaFinAnteriorAInicio() {
    LocalDateTime fechaFinInvalida = fechaInicio.minusHours(1);
    assertThrows(
        IllegalArgumentException.class,
        () -> new Ruta(camion, 45.5, 90, fechaInicio, fechaFinInvalida, paradas)
    );
  }

  @Test
  @DisplayName("Debe fallar si la lista de paradas está vacía")
  void crearRutaParadasVacias() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Ruta(camion, 45.5, 90, fechaInicio, fechaFin, Collections.emptyList())
    );
  }
}
