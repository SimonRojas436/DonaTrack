package ar.edu.utn.frba.ddsi.logistica.mappers;

import ar.edu.utn.frba.ddsi.logistica.dtos.lugares.DestinoDTO;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Destino;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {UbicacionMapper.class})
public interface DestinoMapper {

  Destino toEntity(DestinoDTO dto);

  DestinoDTO toDto(Destino entity);
}
