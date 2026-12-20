package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.CategoriasDonanteAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.categoriasDonante.CategoriaDonanteDTO;
import org.springframework.stereotype.Service;

@Service
public class CategoriasDonanteService {
  private final CategoriasDonanteAdapter categoriasDonanteAdapter;

  public CategoriasDonanteService(
      CategoriasDonanteAdapter categoriasDonanteAdapter
  ) {
    this.categoriasDonanteAdapter = categoriasDonanteAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public CategoriaDonanteDTO obtenerCategoriaDonante() {
    return categoriasDonanteAdapter.obtenerCategoriaDonante();
  }
}
