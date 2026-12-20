package ar.edu.utn.frba.ddsi.donaciones.mappers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.importaciones.ImportacionResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.importaciones.Importacion;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ImportacionMapper {

  ImportacionResponse toResponse(Importacion importacion);
}
