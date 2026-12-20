package ar.edu.utn.frba.ddsi.donaciones.dtos.importaciones;

import java.time.LocalDateTime;

public record ImportacionResponse(
    String id,
    String nombreArchivo,
    String rutaArchivo,
    boolean procesada,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaProcesamiento
) {}
