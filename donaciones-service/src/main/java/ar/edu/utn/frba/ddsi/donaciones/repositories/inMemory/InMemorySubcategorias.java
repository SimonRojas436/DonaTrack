package ar.edu.utn.frba.ddsi.donaciones.repositories.inMemory;

import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Categoria;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import ar.edu.utn.frba.ddsi.donaciones.repositories.SubcategoriasRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@Service
public class InMemorySubcategorias implements SubcategoriasRepository {
  private final List<Subcategoria> subcategorias = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Subcategoria save(Subcategoria subcategoria) {
    if(subcategoria.getId() == null) {
      //subcategoria.setId(UUID.randomUUID().toString());
      subcategorias.add(subcategoria);
      return subcategoria;
    }
    subcategorias.add(subcategoria);
    return subcategoria;
  }

  @Override
  public Optional<Subcategoria> findById(String id) {
    return subcategorias.stream()
        .filter(s -> s.getId().equals(id))
        .findFirst();
  }

  @Override
  public List<Subcategoria> findAll() {
    return this.subcategorias;
  }

  @Override
  public void softDeleteByCategoriaId(String id) {

  }
}
