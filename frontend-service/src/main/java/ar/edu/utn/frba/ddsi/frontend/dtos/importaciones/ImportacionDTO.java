package ar.edu.utn.frba.ddsi.frontend.dtos.importaciones;

import java.time.LocalDateTime;

public record ImportacionDTO(
    String id,
    String nombreArchivo,
    String rutaArchivo,
    boolean procesada,
    LocalDateTime fechaCreacion,
    LocalDateTime fechaProcesamiento
) {}
