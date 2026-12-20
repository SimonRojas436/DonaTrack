package ar.edu.utn.frba.ddsi.logistica.mappers;

import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaResponse;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {DestinoMapper.class, CamionMapper.class})
public interface EntregaMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "estadoEntrega", ignore = true)
  @Mapping(target = "camion", ignore = true)
  @Mapping(target = "urlFotos", ignore = true)
  Entrega toEntity(EntregaCreateRequest req);

  EntregaResponse toResponse(Entrega entrega);
}