package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaUpdateDTO;
import java.util.List;

public interface CategoriasAdapter {

  CategoriaDTO crearCategoria(CategoriaCreateDTO dto);

  CategoriaDTO actualizarCategoria(String id, CategoriaUpdateDTO dto);

  void eliminarCategoria(String id);

  List<CategoriaDTO> obtenerCategorias();
}
