package ar.edu.utn.frba.ddsi.donaciones.mappers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias.SubcategoriaCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias.SubcategoriaResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Categoria;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SubcategoriaMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(source = "categoria", target = "categoria")
  @Mapping(source = "request.nombre", target = "nombre")
  Subcategoria toEntity(SubcategoriaCreateRequest request, Categoria categoria);


  @Mapping(source = "categoria.nombre", target = "categoria")
  SubcategoriaResponse toResponse(Subcategoria subcategoria);
}
