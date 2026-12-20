package ar.edu.utn.frba.ddsi.logistica.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ar.edu.utn.frba.ddsi.logistica.exceptions.BusinessRuleException;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.EstadoEntrega;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Destino;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Ubicacion;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Entidad de Dominio: ENTREGA")
public class EntregaTest {
  private Entrega entrega;
  private Camion camion;
  private Destino destino;
  private Ubicacion ubicacion;

  @BeforeEach
  void setUp() {
    ubicacion = new Ubicacion(-34.5985, -58.4201, "Av. Corrientes 1234, CABA");
    destino = new Destino("BENEF-001", ubicacion);
    camion = new Camion("AB123CD", 1500.0, 12.0, 2.5);
    entrega = new Entrega("DON-001", "DONANTE-001", destino, 500.0, 5.0);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Test
  @DisplayName("Debe crear una entrega con sus valores por defecto e iniciales")
  void crearEntregaExito() {
    assertNull(entrega.getId());
    assertEquals("DON-001", entrega.getDonacionId());
    assertEquals("DONANTE-001", entrega.getDonanteId());
    assertEquals(destino, entrega.getDestino());
    assertEquals(EstadoEntrega.PENDIENTE, entrega.getEstadoEntrega());
    assertEquals(500.0, entrega.getPesoKg());
    assertEquals(5.0, entrega.getVolumenM3());
    assertNull(entrega.getCamion());
    assertNull(entrega.getUrlFotos());
    assertFalse(entrega.isEliminado());
  }

  @Test
  @DisplayName("Debe permitir enviar a planificar una entrega en estado PENDIENTE")
  void enviarAPlanificarExito() {
    entrega.enviarAPlanificar();
    assertEquals(EstadoEntrega.EN_PLANIFICACION, entrega.getEstadoEntrega());
  }

  @Test
  @DisplayName("Debe fallar al enviar a planificar si la entrega no está PENDIENTE")
  void enviarAPlanificarEstadoInvalido() {
    entrega.enviarAPlanificar();

    assertThrows(
        BusinessRuleException.class,
        () -> entrega.enviarAPlanificar()
    );
  }

  @Test
  @DisplayName("Debe permitir preparar para entrega asignando un camión cuando está EN_PLANIFICACION")
  void prepararParaEntregaExito() {
    entrega.enviarAPlanificar();

    entrega.prepararParaEntrega(camion);

    assertEquals(EstadoEntrega.LISTA_PARA_ENTREGAR, entrega.getEstadoEntrega());
    assertEquals(camion, entrega.getCamion());
  }

  @Test
  @DisplayName("Debe fallar al preparar para entrega si no está en proceso de PLANIFICACION")
  void prepararParaEntregaEstadoInvalido() {
    assertThrows(
        BusinessRuleException.class,
        () -> entrega.prepararParaEntrega(camion)
    );
  }

  @Test
  @DisplayName("Debe fallar al preparar para entrega si el camión a asignar es nulo")
  void prepararParaEntregaCamionNull() {
    entrega.enviarAPlanificar();

    assertThrows(
        IllegalArgumentException.class,
        () -> entrega.prepararParaEntrega(null)
    );
  }

  @Test
  @DisplayName("Debe permitir rebotar de planificación volviendo a estado PENDIENTE y desasignando camión")
  void rebotarDePlanificacionExito() {
    entrega.enviarAPlanificar();

    entrega.rebotarDePlanificacion();

    assertEquals(EstadoEntrega.PENDIENTE, entrega.getEstadoEntrega());
    assertNull(entrega.getCamion());
  }

  @Test
  @DisplayName("Debe fallar al rebotar de planificación si no está EN_PLANIFICACION")
  void rebotarDePlanificacionEstadoInvalido() {
    assertThrows(
        BusinessRuleException.class,
        () -> entrega.rebotarDePlanificacion()
    );
  }

  @Test
  @DisplayName("Debe permitir iniciar ruta validando la patente cuando está LISTA_PARA_ENTREGAR")
  void iniciarRutaExito() {
    entrega.enviarAPlanificar();
    entrega.prepararParaEntrega(camion);

    entrega.iniciarRuta("AB123CD");

    assertEquals(EstadoEntrega.EN_TRASLADO, entrega.getEstadoEntrega());
  }

  @Test
  @DisplayName("Debe fallar al iniciar ruta si la entrega no está LISTA_PARA_ENTREGAR")
  void iniciarRutaEstadoInvalido() {
    assertThrows(
        BusinessRuleException.class,
        () -> entrega.iniciarRuta("AB123CD")
    );
  }

  @Test
  @DisplayName("Debe fallar al iniciar ruta si la patente del camión no coincide con la asignada")
  void iniciarRutaPatenteNoCoincide() {
    entrega.enviarAPlanificar();
    entrega.prepararParaEntrega(camion);

    assertThrows(
        BusinessRuleException.class,
        () -> entrega.iniciarRuta("PATENTE-INCORRECTA")
    );
  }

  @Test
  @DisplayName("Debe fallar al iniciar ruta si la patente ingresada para verificar está vacía")
  void iniciarRutaPatenteVacia() {
    entrega.enviarAPlanificar();
    entrega.prepararParaEntrega(camion);

    assertThrows(
        IllegalArgumentException.class,
        () -> entrega.iniciarRuta("")
    );
  }

  @Test
  @DisplayName("Debe permitir registrar el éxito de la entrega adjuntando fotos cuando está EN_TRASLADO")
  void registrarExitoEntregaExito() {
    entrega.enviarAPlanificar();
    entrega.prepararParaEntrega(camion);
    entrega.iniciarRuta("AB123CD");

    List<String> fotos = List.of("https://s3.com/comprobante1.jpg");
    entrega.registrarExitoEntrega(fotos);

    assertEquals(EstadoEntrega.ENTREGADA, entrega.getEstadoEntrega());
    assertEquals(fotos, entrega.getUrlFotos());
  }

  @Test
  @DisplayName("Debe fallar al registrar éxito si la entrega no está EN_TRASLADO")
  void registrarExitoEntregaEstadoInvalido() {
    List<String> fotos = List.of("https://s3.com/comprobante1.jpg");

    assertThrows(
        BusinessRuleException.class,
        () -> entrega.registrarExitoEntrega(fotos)
    );
  }

  @Test
  @DisplayName("Debe fallar al registrar éxito si la lista de fotos comprobantes está vacía")
  void registrarExitoEntregaFotosVacias() {
    entrega.enviarAPlanificar();
    entrega.prepararParaEntrega(camion);
    entrega.iniciarRuta("AB123CD");

    assertThrows(
        IllegalArgumentException.class,
        () -> entrega.registrarExitoEntrega(Collections.emptyList())
    );
  }

  @Test
  @DisplayName("Debe permitir registrar fallo de entrega cuando está EN_TRASLADO")
  void registrarFalloEntregaExito() {
    entrega.enviarAPlanificar();
    entrega.prepararParaEntrega(camion);
    entrega.iniciarRuta("AB123CD");

    entrega.registrarFalloEntrega();

    assertEquals(EstadoEntrega.NO_RECIBIDA, entrega.getEstadoEntrega());
  }

  @Test
  @DisplayName("Debe fallar al registrar fallo si la entrega no está EN_TRASLADO")
  void registrarFalloEntregaEstadoInvalido() {
    assertThrows(
        BusinessRuleException.class,
        () -> entrega.registrarFalloEntrega()
    );
  }

  @Test
  @DisplayName("Debe permitir replanificar una entrega en estado NO_RECIBIDA volviendo a PENDIENTE")
  void replanificarExito() {
    entrega.enviarAPlanificar();
    entrega.prepararParaEntrega(camion);
    entrega.iniciarRuta("AB123CD");
    entrega.registrarFalloEntrega();

    entrega.replanificar();

    assertEquals(EstadoEntrega.PENDIENTE, entrega.getEstadoEntrega());
    assertNull(entrega.getCamion());
  }

  @Test
  @DisplayName("Debe fallar al replanificar si la entrega no está en estado NO_RECIBIDA")
  void replanificarEstadoInvalido() {
    assertThrows(
        BusinessRuleException.class,
        () -> entrega.replanificar()
    );
  }

  @Test
  @DisplayName("Debe aplicar la baja lógica a la entrega")
  void eliminarEntrega() {
    entrega.eliminar();
    assertTrue(entrega.isEliminado());
  }
}
