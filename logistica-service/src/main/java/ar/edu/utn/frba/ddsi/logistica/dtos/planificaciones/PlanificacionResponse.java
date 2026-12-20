package ar.edu.utn.frba.ddsi.logistica.dtos.planificaciones;

import ar.edu.utn.frba.ddsi.logistica.entities.planificaciones.EstadoPlanificacion;
import java.time.LocalDateTime;

public record PlanificacionResponse(
    String id,
    LocalDateTime fechaCreacion,
    EstadoPlanificacion estado
) {}
