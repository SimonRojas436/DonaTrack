package ar.edu.utn.frba.ddsi.donaciones.mappers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteHumanoCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteJuridicoCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donantes.DonanteResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.Donante;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DonanteMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(source = "usuarioId", target = "usuarioId")
  @Mapping(target = "donaciones", ignore = true)
  @Mapping(target = "tipoPersona", constant = "HUMANA")
  @Mapping(target = "tipoJuridico", ignore = true)
  @Mapping(target = "rubro", ignore = true)
  @Mapping(target = "eliminado", ignore = true)
  Donante toEntity(String usuarioId, DonanteHumanoCreateRequest request);

  @Mapping(target = "id", ignore = true)
  @Mapping(source = "usuarioId", target = "usuarioId")
  @Mapping(target = "donaciones", ignore = true)
  @Mapping(source = "request.razonSocial", target = "nombre")
  @Mapping(target = "tipoPersona", constant = "JURIDICA")
  @Mapping(target = "fechaDeNacimiento", ignore = true)
  @Mapping(target = "genero", ignore = true)
  @Mapping(target = "eliminado", ignore = true)
  Donante toEntity(String usuarioId, DonanteJuridicoCreateRequest request);

  DonanteResponse toResponse(Donante donante);
}
