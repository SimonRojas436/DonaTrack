package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.CategoriasAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.categorias.CategoriaUpdateDTO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockCategorias implements CategoriasAdapter {

  private final List<CategoriaDTO> mockCategorias = new ArrayList<>(List.of(
      new CategoriaDTO("cat1", "Alimentos"),
      new CategoriaDTO("cat2", "Inmuebles"),
      new CategoriaDTO("cat3", "Vestimenta"),
      new CategoriaDTO("cat4", "Higiene")
  ));

  @Override
  public CategoriaDTO crearCategoria(CategoriaCreateDTO dto) {
    CategoriaDTO nueva = new CategoriaDTO("cat" + (mockCategorias.size() + 1), dto.nombre());
    mockCategorias.add(nueva);
    return nueva;
  }

  @Override
  public CategoriaDTO actualizarCategoria(String id, CategoriaUpdateDTO dto) {
    for (int i = 0; i < mockCategorias.size(); i++) {
      if (mockCategorias.get(i).id().equals(id)) {
        CategoriaDTO actualizada = new CategoriaDTO(id, dto.nombre());
        mockCategorias.set(i, actualizada);
        return actualizada;
      }
    }
    return null;
  }

  @Override
  public void eliminarCategoria(String id) {
    mockCategorias.removeIf(c -> c.id().equals(id));
  }

  @Override
  public List<CategoriaDTO> obtenerCategorias() {
    return mockCategorias;
  }
}