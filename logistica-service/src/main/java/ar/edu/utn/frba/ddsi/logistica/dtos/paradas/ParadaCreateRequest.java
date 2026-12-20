package ar.edu.utn.frba.ddsi.logistica.dtos.paradas;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.Instant;

public record ParadaCreateRequest(

    @Positive(message = "El número de parada debe ser un número positivo")
    int numeroParada,

    @NotBlank(message = "El ID de entrega es obligatorio")
    String entregaId,

    @NotNull(message = "La fecha de llegada estimada no puede ser nula")
    Instant llegadaEstimada
) {}