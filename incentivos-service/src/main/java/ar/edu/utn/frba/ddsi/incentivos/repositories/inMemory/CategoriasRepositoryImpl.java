package ar.edu.utn.frba.ddsi.incentivos.repositories.inMemory;

import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.CategoriaDonante;
import ar.edu.utn.frba.ddsi.incentivos.repositories.CategoriasRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

//@Service
public class CategoriasRepositoryImpl implements CategoriasRepository {
  private final List<CategoriaDonante> categorias = new ArrayList<>();

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public CategoriaDonante save(CategoriaDonante categoria) {
    if (categoria.getId() == null) {
      //categoria.setId(UUID.randomUUID().toString());
      categorias.add(categoria);
      return categoria;
    }
    deleteById(categoria.getId());
    categorias.add(categoria);
    return categoria;
  }

  @Override
  public Optional<CategoriaDonante> findById(String id) {
    return categorias.stream()
        .filter(c -> c.getId().equals(id))
        .findFirst();
  }

  @Override
  public Optional<CategoriaDonante> findInicial() {
    Set<String> idsSiguientes = categorias.stream()
        .map(CategoriaDonante::getSiguienteCategoria)
        .filter(Objects::nonNull)
        .map(CategoriaDonante::getId)
        .collect(Collectors.toSet());

    return categorias.stream()
        .filter(c -> !idsSiguientes.contains(c.getId()))
        .findFirst();
  }

  @Override
  public List<CategoriaDonante> findAll() {
    return new ArrayList<>(categorias);
  }

  @Override
  public void deleteById(String id) {
    categorias.removeIf(c -> c.getId().equals(id));
  }
}
