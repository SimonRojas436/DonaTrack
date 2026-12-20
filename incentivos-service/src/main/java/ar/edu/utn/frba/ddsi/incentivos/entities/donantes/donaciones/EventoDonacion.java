package ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones;

import java.time.LocalDateTime;

public record EventoDonacion(
    String donacionId,
    String donanteId,
    String beneficiarioId,
    String categoria,
    int cantidadBienes,
    boolean exitosa,
    LocalDateTime fechaHoraEventoDonacion
) {}
