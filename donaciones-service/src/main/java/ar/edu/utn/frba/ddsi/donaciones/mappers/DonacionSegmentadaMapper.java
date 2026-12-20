package ar.edu.utn.frba.ddsi.donaciones.mappers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.DonacionSegmentadaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.cambioEstado.CambioEstadoDonacionResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.graphql.BienGqlResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.graphql.CambioEstadoGqlResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.graphql.DonacionGqlResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.bienes.Bien;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.CambioEstadoDonacion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = { BienMapper.class })
public interface DonacionSegmentadaMapper {

  // --- REST --- //
  @Mapping(target = "donacionTotalId", source = "donacionTotal.id")
  @Mapping(target = "subcategoria", source = "subcategoria.nombre")
  @Mapping(target = "categoria", source = "subcategoria.categoria.nombre")
  @Mapping(target = "cambiosEstado", source = "cambiosDeEstadoParaTrazabilidad")
  @Mapping(target = "necesidadSatisfechaId", source = "necesidadSatisfecha.id")
  @Mapping(target = "entidadBeneficiaria", source = "necesidadSatisfecha.entidadBeneficiaria.razonSocial")
  DonacionSegmentadaResponse toResponse(DonacionSegmentada donacionSegmentada);

  CambioEstadoDonacionResponse toCambioEstadoResponse(CambioEstadoDonacion cambioEstadoDonacion);


  // --- GraphQL --- //
  @Mapping(target = "donacionTotalId", source = "donacionTotal.id")
  @Mapping(target = "donanteId", source = "donacionTotal.donante.id")
  @Mapping(target = "subcategoria", source = "subcategoria.nombre")
  @Mapping(target = "categoria", source = "subcategoria.categoria.nombre")
  @Mapping(target = "cambiosEstado", source = "cambiosDeEstadoParaTrazabilidad")
  @Mapping(target = "necesidadSatisfechaId", source = "necesidadSatisfecha.id")
  @Mapping(target = "entidadBeneficiaria", source = "necesidadSatisfecha.entidadBeneficiaria.razonSocial")
  DonacionGqlResponse toGqlResponse(DonacionSegmentada donacionSegmentada);

  @Mapping(target = "unidadMedida", source = "subcategoria.unidadMedida")
  @Mapping(target = "subcategoriaId", source = "subcategoria.id")
  @Mapping(target = "perecedera", source = "subcategoria.perecedera")
  BienGqlResponse toGqlBien(Bien bien);

  CambioEstadoGqlResponse toGqlCambio(CambioEstadoDonacion cambio);
}

