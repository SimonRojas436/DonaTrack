package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.MisionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.misiones.SecuenciaMisionesDTO;
import org.springframework.stereotype.Service;

@Service
public class MisionesService {
  private final MisionesAdapter misionesAdapter;

  public MisionesService(
      MisionesAdapter misionesAdapter
  ) {
    this.misionesAdapter = misionesAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public SecuenciaMisionesDTO obtenerSecuenciaMisionesPorDonante(String donanteId) {
    return misionesAdapter.obtenerSecuenciaMisionesPorDonante();
  }
}
