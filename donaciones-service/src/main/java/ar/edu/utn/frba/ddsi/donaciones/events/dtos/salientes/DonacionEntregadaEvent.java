package ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes;

import java.time.LocalDateTime;

public record DonacionEntregadaEvent(
    String donacionId,
    String donanteId,
    String beneficiarioId,
    String categoria,
    int cantidadBienes,
    LocalDateTime fechaHora
) {}
