package ar.edu.utn.frba.ddsi.logistica.mappers;

import ar.edu.utn.frba.ddsi.logistica.dtos.planificaciones.PlanificacionResponse;
import ar.edu.utn.frba.ddsi.logistica.entities.planificaciones.Planificacion;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PlanificacionMapper {

  PlanificacionResponse toResponse(Planificacion planificacion);
}
