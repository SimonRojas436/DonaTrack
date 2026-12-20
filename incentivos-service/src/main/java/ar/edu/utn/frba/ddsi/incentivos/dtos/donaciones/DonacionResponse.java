package ar.edu.utn.frba.ddsi.incentivos.dtos.donaciones;

import java.time.LocalDateTime;

public record DonacionResponse(
    String id,
    String donanteId,
    String beneficiarioId,
    String categoria,
    int cantidadBienes,
    boolean exitosa,
    LocalDateTime fechaHoraCreacion,
    LocalDateTime fechaHoraEntrega
) {}
