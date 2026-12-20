package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.propuestasAsignacion.PropuestaAsignacionPageDTO;

public interface PropuestasAsignacionAdapter {

  PropuestaAsignacionPageDTO obtenerPropuestas(String estado, int page, int size);

  void aceptarPropuestaAsignacionPorId(String propuestaId, String necesidadSugeridaId);
}
