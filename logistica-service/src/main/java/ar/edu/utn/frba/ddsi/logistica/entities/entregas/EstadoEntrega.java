package ar.edu.utn.frba.ddsi.logistica.entities.entregas;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EstadoEntrega {
  PENDIENTE("PENDIENTE", "Pendiente"),
  EN_PLANIFICACION("EN_PLANIFICACION", "En planificación"),
  LISTA_PARA_ENTREGAR("LISTA_PARA_ENTREGAR", "Lista para entregar"),
  EN_TRASLADO("EN_TRASLADO", "En traslado"),
  ENTREGADA("ENTREGADA", "Entregada"),
  NO_RECIBIDA("NO_RECIBIDA", "No recibida");

  private final String codigo;
  private final String descripcion;
}