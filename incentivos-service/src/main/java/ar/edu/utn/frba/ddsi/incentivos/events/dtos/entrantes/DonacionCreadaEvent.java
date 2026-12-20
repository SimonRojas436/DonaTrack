package ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DonacionCreadaEvent(
    String donacionId,
    String donanteId,
    String categoria,
    int cantidadBienes,
    LocalDateTime fechaHoraDonacionCreacion
) {}
