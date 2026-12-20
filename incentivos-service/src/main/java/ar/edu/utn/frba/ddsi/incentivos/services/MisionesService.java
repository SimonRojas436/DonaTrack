package ar.edu.utn.frba.ddsi.incentivos.services;

import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionResponse;
import java.util.List;

public interface MisionesService {

  MisionResponse crearMision(MisionCreateRequest req);

  MisionResponse obtenerMisionPorId(String id);

  List<MisionResponse> obtenerMisiones();
}
