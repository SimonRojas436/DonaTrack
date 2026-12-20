package ar.edu.utn.frba.ddsi.frontend.adapters.logisticaServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.EstadoFlotaDTO;

public interface CamionesAdapter {

  CamionDTO crearCamion(CamionCreateDTO dto);

  CamionPageDTO obtenerCamiones(int page, int size);

  EstadoFlotaDTO obtenerEstadoFlota();

  void eliminarCamionPorId(String id);
}
