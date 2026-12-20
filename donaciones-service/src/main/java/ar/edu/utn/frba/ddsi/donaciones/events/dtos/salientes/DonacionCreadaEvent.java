package ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes;

import java.time.LocalDateTime;

public record DonacionCreadaEvent(
    String donacionId,
    String donanteId,
    String categoria,
    int cantidadBienes,
    LocalDateTime fechaHoraDonacionCreacion
) {}
