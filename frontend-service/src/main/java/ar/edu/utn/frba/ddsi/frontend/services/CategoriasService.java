package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.CategoriasAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaUpdateDTO;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CategoriasService {
  private final CategoriasAdapter categoriasAdapter;

  public CategoriasService(
      CategoriasAdapter categoriasAdapter
  ) {
    this.categoriasAdapter = categoriasAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public CategoriaDTO crearCategoria(CategoriaCreateDTO dto) {
    return categoriasAdapter.crearCategoria(dto);
  }

  public CategoriaDTO actualizarCategoria(String id, CategoriaUpdateDTO dto) {
    return categoriasAdapter.actualizarCategoria(id, dto);
  }

  public void eliminarCategoria(String id) {
    categoriasAdapter.eliminarCategoria(id);
  }

  public List<CategoriaDTO> obtenerCategorias() {
    return categoriasAdapter.obtenerCategorias();
  }
}