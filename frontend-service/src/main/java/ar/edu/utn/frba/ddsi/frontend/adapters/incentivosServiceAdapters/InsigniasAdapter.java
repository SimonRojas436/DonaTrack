package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.insignias.InsigniaDTO;
import java.util.List;

public interface InsigniasAdapter {

  List<InsigniaDTO> obtenerInsignias();

  List<InsigniaDTO> obtenerInsigniasPorDonante();
}
