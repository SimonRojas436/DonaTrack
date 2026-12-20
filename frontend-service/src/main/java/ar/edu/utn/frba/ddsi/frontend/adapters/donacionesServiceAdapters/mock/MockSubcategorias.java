package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.SubcategoriasAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias.SubcategoriaUpdateDTO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockSubcategorias implements SubcategoriasAdapter {

  private final List<SubcategoriaDTO> mockSubcategorias = new ArrayList<>(List.of(
      new SubcategoriaDTO("sub1", "Fideos", "Alimentos", "UNIDADES", true),
      new SubcategoriaDTO("sub2", "Arroz", "Alimentos", "KILOGRAMOS", true),
      new SubcategoriaDTO("sub3", "Bancos", "Inmuebles", "UNIDADES", false),
      new SubcategoriaDTO("sub4", "Sillas", "Inmuebles", "UNIDADES", false),
      new SubcategoriaDTO("sub5", "Camperas", "Vestimenta", "UNIDADES", false)
  ));

  @Override
  public SubcategoriaDTO crearSubcategoria(SubcategoriaCreateDTO dto) {
    SubcategoriaDTO nueva = new SubcategoriaDTO(
        "sub" + (mockSubcategorias.size() + 1),
        dto.nombre(),
        dto.categoriaId(),
        dto.unidadMedida(),
        dto.perecedera()
    );
    mockSubcategorias.add(nueva);
    return nueva;
  }

  @Override
  public SubcategoriaDTO actualizarSubcategoria(String id, SubcategoriaUpdateDTO dto) {
    for (int i = 0; i < mockSubcategorias.size(); i++) {
      if (mockSubcategorias.get(i).id().equals(id)) {
        SubcategoriaDTO actualizada = new SubcategoriaDTO(
            id,
            dto.nombre(),
            dto.categoriaId(),
            dto.unidadMedida(),
            dto.perecedera()
        );
        mockSubcategorias.set(i, actualizada);
        return actualizada;
      }
    }
    return null;
  }

  @Override
  public void eliminarSubcategoria(String id) {
    mockSubcategorias.removeIf(s -> s.id().equals(id));
  }

  @Override
  public List<SubcategoriaDTO> obtenerSubcategorias() {
    return mockSubcategorias;
  }
}