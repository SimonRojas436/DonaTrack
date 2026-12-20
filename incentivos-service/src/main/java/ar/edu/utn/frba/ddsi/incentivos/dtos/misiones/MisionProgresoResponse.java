package ar.edu.utn.frba.ddsi.incentivos.dtos.misiones;

import java.time.LocalDate;

public record MisionProgresoResponse(
    String id,
    String donanteId,
    MisionResponse mision,
    int cantidadActual,
    int objetivo,
    boolean completado,
    LocalDate fechaUltimaModificacion,
    LocalDate fechaCompletado
) {}
