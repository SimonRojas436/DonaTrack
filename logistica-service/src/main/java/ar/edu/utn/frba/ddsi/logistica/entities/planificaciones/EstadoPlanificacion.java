package ar.edu.utn.frba.ddsi.logistica.entities.planificaciones;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EstadoPlanificacion {
  PENDIENTE("PENDIENTE", "Pendiente"),
  EN_PROCESO("EN_PROCESO", "En proceso"),
  COMPLETADA("COMPLETADA", "Completada"),
  FALLIDA("FALLIDA", "Fallida");

  private final String codigo;
  private final String descripcion;
}
