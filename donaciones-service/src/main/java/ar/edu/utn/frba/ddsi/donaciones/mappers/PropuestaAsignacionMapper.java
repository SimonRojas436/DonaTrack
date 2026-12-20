package ar.edu.utn.frba.ddsi.donaciones.mappers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.asignaciones.propuestaAsignacion.PropuestaAsignacionResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.PropuestaAsignacion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = { NecesidadSugeridaMapper.class })
public interface PropuestaAsignacionMapper {

  @Mapping(target = "donacionSegmentadaId", source = "donacionSegmentada.id")
  PropuestaAsignacionResponse toResponse(PropuestaAsignacion propuestaAsignacion);
}