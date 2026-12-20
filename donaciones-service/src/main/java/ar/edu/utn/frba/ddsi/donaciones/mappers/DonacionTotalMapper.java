package ar.edu.utn.frba.ddsi.donaciones.mappers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesTotales.DonacionTotalCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesTotales.DonacionTotalResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionTotal;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.Donante;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = { BienMapper.class })
public interface DonacionTotalMapper {

  @Mapping(target = "donanteId", source = "donante.id")
  DonacionTotalResponse toResponse(DonacionTotal donacionTotal);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "donante", source = "donante")
  @Mapping(target = "descripcion", source = "request.descripcion")
  @Mapping(target = "donacionesSegmentadas", ignore = true)
  DonacionTotal toEntity(DonacionTotalCreateRequest request, Donante donante);
}
