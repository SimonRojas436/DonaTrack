package ar.edu.utn.frba.ddsi.logistica.mappers;

import ar.edu.utn.frba.ddsi.logistica.dtos.lugares.UbicacionDTO;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Ubicacion;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UbicacionMapper {

  Ubicacion toEntity(UbicacionDTO dto);

  UbicacionDTO toDto(Ubicacion ubicacion);
}
