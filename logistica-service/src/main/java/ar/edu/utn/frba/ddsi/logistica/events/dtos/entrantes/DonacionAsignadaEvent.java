package ar.edu.utn.frba.ddsi.logistica.events.dtos.entrantes;

import java.time.LocalDate;

public record DonacionAsignadaEvent(
    String donacionId,
    String necesidadId,
    String donanteId,
    String beneficiarioId,
    double pesoKg,
    double volumenM3,
    String direccionDestino,
    double latitudDestino,
    double longitudDestino,
    LocalDate fechaAsignacion
) {}
