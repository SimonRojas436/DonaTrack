package ar.edu.utn.frba.ddsi.frontend.dtos.misiones;

import java.time.LocalDate;

public record MisionProgresoDTO(
    String id,
    String donanteId,
    MisionDTO mision,
    int cantidadActual,
    int objetivo,
    boolean completado,
    LocalDate fechaUltimaModificacion,
    LocalDate fechaCompletado
) {

  public int porcentaje() {
    int obj = Math.max(objetivo, 1);
    return Math.min(100, (cantidadActual * 100) / obj);
  }
}