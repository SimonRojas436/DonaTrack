package ar.edu.utn.frba.ddsi.donaciones.services;

import ar.edu.utn.frba.ddsi.donaciones.dtos.categorias.CategoriaCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.categorias.CategoriaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.categorias.CategoriaUpdateRequest;
import java.util.List;

public interface CategoriasService {

  CategoriaResponse crearCategoria(CategoriaCreateRequest req);

  CategoriaResponse actualizarCategoria(String id, CategoriaUpdateRequest req);

  CategoriaResponse obtenerCategoriaPorId(String id);

  List<CategoriaResponse> obtenerCategorias();

  void eliminarCategoriaPorId(String id);
}
