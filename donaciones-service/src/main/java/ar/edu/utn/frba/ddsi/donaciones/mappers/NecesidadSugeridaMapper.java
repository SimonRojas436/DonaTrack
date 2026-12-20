package ar.edu.utn.frba.ddsi.donaciones.mappers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.asignaciones.necesidadSugerida.NecesidadSugeridaResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.asignaciones.NecesidadSugerida;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NecesidadSugeridaMapper {

  @Mapping(target = "necesidadId", source = "necesidad.id")
  @Mapping(target = "razonSocialBeneficiario", source = "necesidad.entidadBeneficiaria.razonSocial")
  @Mapping(target = "descripcionNecesidad", source = "necesidad.descripcion")
  @Mapping(target = "tipoAlgoritmoAsignacion", source = "algoritmo")
  NecesidadSugeridaResponse toResponse(NecesidadSugerida necesidadSugerida);
}