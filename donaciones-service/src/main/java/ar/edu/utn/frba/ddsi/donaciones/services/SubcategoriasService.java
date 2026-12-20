package ar.edu.utn.frba.ddsi.donaciones.services;

import ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias.SubcategoriaCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias.SubcategoriaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias.SubcategoriaUpdateRequest;
import java.util.List;

public interface SubcategoriasService {

  SubcategoriaResponse crearSubcategoria(SubcategoriaCreateRequest req);

  SubcategoriaResponse actualizarSubcategoria(String id, SubcategoriaUpdateRequest req);

  SubcategoriaResponse obtenerSubcategoriaPorId(String id);

  List<SubcategoriaResponse> obtenerSubcategorias();

  void eliminarSubcategoriaPorId(String id);
}
