package ar.edu.utn.frba.ddsi.donaciones.mappers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.bienes.BienCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.bienes.BienResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.bienes.Bien;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BienMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "nombre", source = "request.nombre")
  @Mapping(target = "descripcion", source = "request.descripcion")
  @Mapping(target = "marca", source = "request.marca")
  @Mapping(target = "fechaVencimiento", source = "request.fechaVencimiento")
  @Mapping(target = "estado", source = "request.estado")
  @Mapping(target = "cantidad", source = "request.cantidad")
  @Mapping(target = "pesoKg", source = "request.pesoKg")
  @Mapping(target = "volumenM3", expression = "java(request.calcularVolumenUnitarioM3())")
  @Mapping(target = "urlFoto", source = "request.urlFoto")
  @Mapping(target = "subcategoria", source = "subcategoria")
  Bien toEntity(BienCreateRequest request, Subcategoria subcategoria);

  @Mapping(target = "subcategoriaId", source = "subcategoria.id")
  @Mapping(target = "unidadMedida", source = "subcategoria.unidadMedida")
  @Mapping(target = "perecedera", source = "subcategoria.perecedera")
  BienResponse toResponse(Bien bien);
}
