package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaUpdateDTO;
import java.util.List;

public interface SubcategoriasAdapter {

  SubcategoriaDTO crearSubcategoria(SubcategoriaCreateDTO dto);

  SubcategoriaDTO actualizarSubcategoria(String id, SubcategoriaUpdateDTO dto);

  void eliminarSubcategoria(String id);

  List<SubcategoriaDTO> obtenerSubcategorias();
}
