package ar.edu.utn.frba.ddsi.logistica.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Destino;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Ubicacion;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Parada;
import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Entidad de Dominio: PARADA")
public class ParadaTest {
  private Parada parada;
  private Entrega entrega;

  @BeforeEach
  void setUp() {
    Ubicacion ubicacion = new Ubicacion(-34.5985, -58.4201, "Av. Corrientes 1234, CABA");
    Destino destino = new Destino("BENEF-001", ubicacion);
    entrega = new Entrega("DON-001", "DONANTE-001", destino, 500.0, 5.0);

    parada = new Parada(1, entrega, LocalDateTime.now().plusHours(2));
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Test
  @DisplayName("Debe crear una parada con número, entrega y fecha estimada válidas")
  void crearParadaExito() {
    assertEquals(1, parada.getNumeroParada());
    assertEquals(entrega, parada.getEntrega());
  }

  @Test
  @DisplayName("Debe actualizar atributos utilizando sus setters validados")
  void modificarAtributosConSettersDirectos() {
    LocalDateTime nuevaFecha = LocalDateTime.now().plusHours(4);
    parada.setNumeroParada(2);
    parada.setFechaLlegadaEstimada(nuevaFecha);

    assertEquals(2, parada.getNumeroParada());
    assertEquals(nuevaFecha, parada.getFechaLlegadaEstimada());
  }

  @Test
  @DisplayName("Debe fallar si el número de parada es menor o igual a cero")
  void crearParadaNumeroInvalido() {
    LocalDateTime fecha = LocalDateTime.now().plusHours(1);
    assertThrows(
        IllegalArgumentException.class,
        () -> new Parada(0, entrega, fecha)
    );
  }

  @Test
  @DisplayName("Debe fallar si la entrega asociada a la parada es nula")
  void crearParadaEntregaNull() {
    LocalDateTime fecha = LocalDateTime.now().plusHours(1);
    assertThrows(
        IllegalArgumentException.class,
        () -> new Parada(1, null, fecha)
    );
  }

  @Test
  @DisplayName("Debe fallar si la fecha de llegada estimada es nula")
  void crearParadaFechaLlegadaNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Parada(1, entrega, null)
    );
  }
}
