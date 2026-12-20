package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.PropuestasAsignacionAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion.PropuestaAsignacionPageDTO;
import org.springframework.stereotype.Service;

@Service
public class PropuestasAsignacionService {
  private final PropuestasAsignacionAdapter propuestasAsignacionAdapter;

  public PropuestasAsignacionService(
      PropuestasAsignacionAdapter propuestasAsignacionAdapter
  ) {
    this.propuestasAsignacionAdapter = propuestasAsignacionAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public PropuestaAsignacionPageDTO obtenerPropuestasPendientes(int page, int size) {
    return propuestasAsignacionAdapter.obtenerPropuestas("PENDIENTE", page, size);
  }

  public void aceptarPropuestaAsignacionPorId(String propuestaId, String necesidadSugeridaId) {
    propuestasAsignacionAdapter.aceptarPropuestaAsignacionPorId(propuestaId, necesidadSugeridaId);
  }
}
