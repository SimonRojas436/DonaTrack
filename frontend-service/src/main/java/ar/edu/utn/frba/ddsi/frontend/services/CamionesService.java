package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.logisticaServiceAdapters.CamionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionPageDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.EstadoFlotaDTO;
import org.springframework.stereotype.Service;

@Service
public class CamionesService {
  private final CamionesAdapter camionesAdapter;

  public CamionesService(
      CamionesAdapter camionesAdapter
  ) {
    this.camionesAdapter = camionesAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public CamionDTO crearCamion(CamionCreateDTO dto) {
    return camionesAdapter.crearCamion(dto);
  }

  public CamionPageDTO obtenerCamiones(int page, int size) {
    return camionesAdapter.obtenerCamiones(page, size);
  }

  public EstadoFlotaDTO obtenerEstadoFlota() {
    return camionesAdapter.obtenerEstadoFlota();
  }

  public void eliminarCamionPorId(String id) {
    camionesAdapter.eliminarCamionPorId(id);
  }
}
