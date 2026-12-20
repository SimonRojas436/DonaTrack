package ar.edu.utn.frba.ddsi.incentivos.mappers;

import ar.edu.utn.frba.ddsi.incentivos.dtos.categorias.CategoriaCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.categorias.CategoriaResponse;
import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.CategoriaDonante;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {MisionMapper.class})
public interface CategoriaMapper {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "descripcion", source = "req.descripcion")
  @Mapping(target = "misiones", source = "misiones")
  @Mapping(target = "siguienteCategoria", source = "siguienteCategoria")
  CategoriaDonante toEntity(CategoriaCreateRequest req, List<Mision> misiones, CategoriaDonante siguienteCategoria);

  @Mapping(target = "siguienteCategoriaId", source = "siguienteCategoria.id")
  CategoriaResponse toResponse(CategoriaDonante categoria);

  List<CategoriaResponse> toResponseList(List<CategoriaDonante> categorias);
}
