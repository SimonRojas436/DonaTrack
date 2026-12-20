package ar.edu.utn.frba.ddsi.logistica.entities.planificaciones;

import ar.edu.utn.frba.ddsi.logistica.exceptions.BusinessRuleException;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Document(collection = "planificacion")
public class Planificacion {

  @Id
  private String id;

  private LocalDateTime fechaCreacion;

  private EstadoPlanificacion estado;

  public Planificacion() {
    this.id = UUID.randomUUID().toString();
    this.fechaCreacion = LocalDateTime.now();
    this.estado = EstadoPlanificacion.PENDIENTE;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void iniciar() {
    if (this.estado != EstadoPlanificacion.PENDIENTE) {
      throw new BusinessRuleException(
          "Solo se inician planificaciones PENDIENTES. Estado actual: " + this.estado);
    }
    this.estado = EstadoPlanificacion.EN_PROCESO;
  }

  public void completar() {
    if (this.estado != EstadoPlanificacion.EN_PROCESO) {
      throw new BusinessRuleException(
          "No se puede completar una planificación que no esté EN_PROCESO. Estado actual: " + this.estado);
    }
    this.estado = EstadoPlanificacion.COMPLETADA;
  }

  public void fallar() {
    if (this.estado != EstadoPlanificacion.EN_PROCESO) {
      throw new BusinessRuleException(
          "No se puede marcar como fallida una planificación que no esté EN_PROCESO. Estado actual: " + this.estado);
    }
    this.estado = EstadoPlanificacion.FALLIDA;
  }
}