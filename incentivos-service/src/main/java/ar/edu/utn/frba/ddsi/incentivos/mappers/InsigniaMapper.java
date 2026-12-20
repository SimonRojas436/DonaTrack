package ar.edu.utn.frba.ddsi.incentivos.mappers;

import ar.edu.utn.frba.ddsi.incentivos.dtos.insignias.InsigniaCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.insignias.InsigniaResponse;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Insignia;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InsigniaMapper {

  @Mapping(target = "id", ignore = true)
  Insignia toEntity(InsigniaCreateRequest req);

  InsigniaResponse toResponse(Insignia insignia);

  List<InsigniaResponse> toResponseList(List<Insignia> insignias);
}
