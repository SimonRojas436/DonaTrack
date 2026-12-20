package ar.edu.utn.frba.ddsi.logistica.dtos.rutas;

import ar.edu.utn.frba.ddsi.logistica.dtos.paradas.ParadaCreateRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.time.Instant;
import java.util.List;

public record RutaCreateRequest(

    @NotBlank(message = "El ID del camión es obligatorio")
    String camionId,

    @NotBlank(message = "El ID de la ruta asignada es obligatorio")
    String rutaAsignadaId, // aca?

    @NotNull(message = "La fecha de inicio estimada es obligatoria")
    Instant fechaInicioEstimada,

    @NotNull(message = "La fecha de fin estimada es obligatoria")
    Instant fechaFinEstimada,

    @PositiveOrZero(message = "La distancia total debe ser cero o mayor")
    double distanciaTotalKm,

    @PositiveOrZero(message = "La duración total debe ser cero o mayor")
    int duracionTotalMin,

    @NotEmpty(message = "La ruta debe tener al menos una parada")
    @Valid
    List<ParadaCreateRequest> paradas
) {}
