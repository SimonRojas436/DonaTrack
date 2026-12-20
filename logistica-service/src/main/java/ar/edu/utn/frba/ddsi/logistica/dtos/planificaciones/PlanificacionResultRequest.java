package ar.edu.utn.frba.ddsi.logistica.dtos.planificaciones;

import ar.edu.utn.frba.ddsi.logistica.dtos.rutas.RutaCreateRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

public record PlanificacionResultRequest(

    @NotBlank(message = "El requestId es obligatorio")
    String requestId,

    boolean esExitosa,

    @Valid
    List<RutaCreateRequest> rutas,

    List<String> entregasNoAsignadasIds
) {}
