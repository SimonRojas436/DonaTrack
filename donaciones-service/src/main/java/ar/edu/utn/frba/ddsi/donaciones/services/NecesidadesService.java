package ar.edu.utn.frba.ddsi.donaciones.services;

import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadUpdateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadResponse;
import java.time.LocalDate;
import java.util.List;

public interface NecesidadesService {

  NecesidadResponse crearNecesidad(NecesidadCreateRequest r);

  NecesidadResponse obtenerNecesidadPorId(String id);

  NecesidadResponse actualizarNecesidadPorId(String id, NecesidadUpdateRequest r);

  List<NecesidadResponse> obtenerNecesidades();

  void eliminarNecesidadPorId(String id);

  void renovarNecesidadesRecurrentes(LocalDate fechaReferencia);
}
