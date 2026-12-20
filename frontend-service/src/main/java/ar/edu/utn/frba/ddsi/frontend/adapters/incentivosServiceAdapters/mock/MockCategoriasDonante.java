package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.CategoriasDonanteAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.categoriasDonante.CategoriaDonanteDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.misiones.MisionDTO;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockCategoriasDonante implements CategoriasDonanteAdapter {

  @Override
  public CategoriaDonanteDTO obtenerCategoriaDonante() {
    return new CategoriaDonanteDTO(
        "cat1",
        "Donante Plata",
        List.of(),
        "cat2",
        "Donante Oro",
        8,
        2
    );
  }
}
