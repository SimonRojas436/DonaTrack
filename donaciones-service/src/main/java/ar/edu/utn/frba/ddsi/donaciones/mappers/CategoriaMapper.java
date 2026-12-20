package ar.edu.utn.frba.ddsi.donaciones.mappers;

import ar.edu.utn.frba.ddsi.donaciones.dtos.categorias.CategoriaCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.categorias.CategoriaResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Categoria;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

  Categoria toEntity(CategoriaCreateRequest request);

  CategoriaResponse toResponse(Categoria categoria);
}
