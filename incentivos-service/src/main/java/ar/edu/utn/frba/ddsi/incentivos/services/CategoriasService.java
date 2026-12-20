package ar.edu.utn.frba.ddsi.incentivos.services;

import ar.edu.utn.frba.ddsi.incentivos.dtos.categorias.CategoriaCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.categorias.CategoriaResponse;
import java.util.List;

public interface CategoriasService {

  CategoriaResponse crearCategoria(CategoriaCreateRequest req);

  CategoriaResponse obtenerCategoriaPorId(String id);

  List<CategoriaResponse> obtenerCategorias();
}
