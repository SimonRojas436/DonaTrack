package ar.edu.utn.frba.ddsi.donaciones.repositories.inMemory;

import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Categoria;
import ar.edu.utn.frba.ddsi.donaciones.repositories.CategoriasRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//@Service
public class InMemoryCategorias implements CategoriasRepository {
  private final List<Categoria> categorias = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public Categoria save(Categoria categoria) {
    if(categoria.getId() == null) {
      //categoria.setId(UUID.randomUUID().toString());
      categorias.add(categoria);
      return categoria;
    }
    categorias.add(categoria);
    return categoria;
  }

  @Override
  public Optional<Categoria> findById(String id) {
    return categorias.stream()
        .filter(c -> c.getId().equals(id))
        .findFirst();
  }

  @Override
  public List<Categoria> findAll() {
    return this.categorias;
  }
}
