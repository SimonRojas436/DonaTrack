package ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EstadoDonacion {
  EN_DEPOSITO("EN_DEPOSITO", "En Depósito"),
  ASIGNADA("ASIGNADA", "Asignada"),
  LISTA_PARA_ENTREGAR("LISTA_PARA_ENTREGAR", "Lista para Entregar"),
  EN_TRASLADO("EN_TRASLADO", "En Traslado"),
  ENTREGADA("ENTREGADA", "Entregada"),
  ENTREGA_FALLIDA("ENTREGA_FALLIDA", "Entrega Fallida"),
  VENCIDA("VENCIDA", "Vencida");

  private final String codigo;
  private final String descripcion;
}
