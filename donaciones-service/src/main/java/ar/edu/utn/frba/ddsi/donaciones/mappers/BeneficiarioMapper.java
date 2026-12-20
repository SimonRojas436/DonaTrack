package ar.edu.utn.frba.ddsi.donaciones.mappers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.EntidadBeneficiaria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BeneficiarioMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(source = "usuarioId", target = "usuarioId")
  @Mapping(target = "eliminada", ignore = true)
  @Mapping(target = "necesidades", ignore = true)
  EntidadBeneficiaria toEntity(String usuarioId, BeneficiarioCreateRequest request);

  BeneficiarioResponse toResponse(EntidadBeneficiaria beneficiario);
}
