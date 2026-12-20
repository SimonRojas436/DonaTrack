package ar.edu.utn.frba.ddsi.logistica.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import ar.edu.utn.frba.ddsi.logistica.exceptions.BusinessRuleException;
import ar.edu.utn.frba.ddsi.logistica.entities.planificaciones.EstadoPlanificacion;
import ar.edu.utn.frba.ddsi.logistica.entities.planificaciones.Planificacion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Entidad de Dominio: PLANIFICACIÓN")
public class PlanificacionTest {
  private Planificacion planificacion;

  @BeforeEach
  void setUp() {
    planificacion = new Planificacion();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Test
  @DisplayName("Debe crear una planificación con ID, fecha de creación y estado PENDIENTE por defecto")
  void crearPlanificacionExito() {
    assertNotNull(planificacion.getId());
    assertNotNull(planificacion.getFechaCreacion());
    assertEquals(EstadoPlanificacion.PENDIENTE, planificacion.getEstado());
  }

  @Test
  @DisplayName("Debe permitir iniciar una planificación en estado PENDIENTE cambiando a EN_PROCESO")
  void iniciarPlanificacionExito() {
    planificacion.iniciar();
    assertEquals(EstadoPlanificacion.EN_PROCESO, planificacion.getEstado());
  }

  @Test
  @DisplayName("Debe fallar al intentar iniciar una planificación que no está PENDIENTE")
  void iniciarPlanificacionEstadoInvalido() {
    planificacion.iniciar();

    assertThrows(
        BusinessRuleException.class,
        () -> planificacion.iniciar()
    );
  }

  @Test
  @DisplayName("Debe permitir completar una planificación en estado EN_PROCESO")
  void completarPlanificacionExito() {
    planificacion.iniciar();

    planificacion.completar();

    assertEquals(EstadoPlanificacion.COMPLETADA, planificacion.getEstado());
  }

  @Test
  @DisplayName("Debe fallar al intentar completar una planificación que no está EN_PROCESO")
  void completarPlanificacionEstadoInvalido() {
    assertThrows(
        BusinessRuleException.class,
        () -> planificacion.completar()
    );
  }

  @Test
  @DisplayName("Debe permitir marcar como fallida una planificación en estado EN_PROCESO")
  void fallarPlanificacionExito() {
    planificacion.iniciar();

    planificacion.fallar();

    assertEquals(EstadoPlanificacion.FALLIDA, planificacion.getEstado());
  }

  @Test
  @DisplayName("Debe fallar al intentar marcar como fallida una planificación que no está EN_PROCESO")
  void fallarPlanificacionEstadoInvalido() {
    assertThrows(
        BusinessRuleException.class,
        () -> planificacion.fallar()
    );
  }
}
