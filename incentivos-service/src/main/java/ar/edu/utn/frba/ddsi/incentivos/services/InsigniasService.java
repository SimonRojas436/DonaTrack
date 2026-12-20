package ar.edu.utn.frba.ddsi.incentivos.services;

import ar.edu.utn.frba.ddsi.incentivos.dtos.insignias.InsigniaCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.insignias.InsigniaResponse;
import java.util.List;

public interface InsigniasService {

  InsigniaResponse crearInsignia(InsigniaCreateRequest req);

  InsigniaResponse obtenerInsigniaPorId(String id);

  List<InsigniaResponse> obtenerInsignias();
}
