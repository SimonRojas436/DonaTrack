package ar.edu.utn.frba.ddsi.logistica.dtos.paradas;

import java.time.Instant;

public record ParadaResponse(
    int numeroParada,
    String entregaId,
    Instant llegadaEstimada
) {}
