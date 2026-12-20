package ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DonacionEntregadaEvent(
    String donacionId,
    String donanteId,
    String beneficiarioId,
    String categoria,
    int cantidadBienes,
    @JsonAlias("fechaHora") LocalDateTime fechaHoraDonacionEntrega
) {}