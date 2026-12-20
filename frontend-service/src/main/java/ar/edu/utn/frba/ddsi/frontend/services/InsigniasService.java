package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.InsigniasAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.insignias.InsigniaDTO;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class InsigniasService {
  private final InsigniasAdapter insigniasAdapter;

  public InsigniasService(
      InsigniasAdapter insigniasAdapter
  ) {
    this.insigniasAdapter = insigniasAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public List<InsigniaDTO> obtenerInsignias() {
    return insigniasAdapter.obtenerInsignias();
  }

  public List<InsigniaDTO> obtenerInsigniasPorDonante(String donanteId) {
    return insigniasAdapter.obtenerInsigniasPorDonante();
  }
}
