package ar.edu.utn.frba.ddsi.logistica.mappers;

import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionResponse;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CamionMapper {

  @Mapping(target = "id", ignore = true)
  Camion toEntity(CamionCreateRequest req);

  CamionResponse toResponse(Camion req);
}
