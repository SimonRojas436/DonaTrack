package ar.edu.utn.frba.ddsi.logistica.dtos.rutas;

import ar.edu.utn.frba.ddsi.logistica.dtos.paradas.ParadaResponse;

import java.time.LocalDateTime;
import java.util.List;

public record RutaResponse(
    String id,
    String camionId,
    LocalDateTime fechaInicioEstimada,
    LocalDateTime fechaFinEstimada,
    double distanciaTotalKm,
    int duracionTotalMin,
    List<ParadaResponse> paradas
) {}
