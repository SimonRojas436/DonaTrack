package ar.edu.utn.frba.ddsi.donaciones.mappers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.EntidadBeneficiaria;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NecesidadMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(source = "request.descripcion", target = "descripcion")
  @Mapping(source = "subcategoria", target = "subcategoria")
  @Mapping(source = "beneficiario", target = "entidadBeneficiaria")
  @Mapping(source = "request.tipo", target = "tipoNecesidad")
  @Mapping(target = "donacionesSegmentadas", ignore = true)
  Necesidad toEntity(NecesidadCreateRequest request, Subcategoria subcategoria, EntidadBeneficiaria beneficiario);

  @Mapping(source = "entidadBeneficiaria.razonSocial", target = "beneficiario")
  @Mapping(source = "subcategoria.nombre", target = "subcategoria")
  @Mapping(source = "subcategoria.unidadMedida", target = "unidadMedida")
  @Mapping(source = "tipoNecesidad", target = "tipo")
  @Mapping(target = "cantidadAsignada", expression = "java(necesidad.getCantidadAsignada())")
  @Mapping(target = "porcentajeCobertura", expression = "java(necesidad.getPorcentajeCobertura())")
  @Mapping(target = "satisfecha", expression = "java(necesidad.estaSatisfecha())")
  NecesidadResponse toResponse(Necesidad necesidad);
}
