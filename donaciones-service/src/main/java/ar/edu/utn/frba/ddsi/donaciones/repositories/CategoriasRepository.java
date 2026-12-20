package ar.edu.utn.frba.ddsi.donaciones.repositories;

import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Categoria;
import java.util.List;
import java.util.Optional;

public interface CategoriasRepository {

  Categoria save(Categoria categoria);

  Optional<Categoria> findById(String id);

  List<Categoria> findAll();
}
