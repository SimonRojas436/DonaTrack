package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.SubcategoriasAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaUpdateDTO;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SubcategoriasService {
  private final SubcategoriasAdapter subcategoriasAdapter;

  public SubcategoriasService(
      SubcategoriasAdapter subcategoriasAdapter
  ) {
    this.subcategoriasAdapter = subcategoriasAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public SubcategoriaDTO crearSubcategoria(SubcategoriaCreateDTO dto) {
    return subcategoriasAdapter.crearSubcategoria(dto);
  }

  public SubcategoriaDTO actualizarSubcategoria(String id, SubcategoriaUpdateDTO dto) {
    return subcategoriasAdapter.actualizarSubcategoria(id, dto);
  }

  public void eliminarSubcategoria(String id) {
    subcategoriasAdapter.eliminarSubcategoria(id);
  }

  public List<SubcategoriaDTO> obtenerSubcategorias() {
    return subcategoriasAdapter.obtenerSubcategorias();
  }
}