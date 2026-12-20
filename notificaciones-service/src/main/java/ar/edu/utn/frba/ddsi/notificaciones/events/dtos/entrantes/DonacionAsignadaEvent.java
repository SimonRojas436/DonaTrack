package ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DonacionAsignadaEvent(
    String donacionId,
    String necesidadId,
    String donanteId,
    String beneficiarioId,
    LocalDate fechaAsignacion
) {}
