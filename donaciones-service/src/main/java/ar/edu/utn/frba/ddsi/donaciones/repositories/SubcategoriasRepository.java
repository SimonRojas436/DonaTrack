package ar.edu.utn.frba.ddsi.donaciones.repositories;

import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import java.util.List;
import java.util.Optional;

public interface SubcategoriasRepository {

  Subcategoria save(Subcategoria subcategoria);

  Optional<Subcategoria> findById(String id);

  List<Subcategoria> findAll();

  void softDeleteByCategoriaId(String id);
}
