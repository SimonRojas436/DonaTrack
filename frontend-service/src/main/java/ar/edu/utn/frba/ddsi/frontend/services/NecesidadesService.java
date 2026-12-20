package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.NecesidadesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadPageDTO;
import org.springframework.stereotype.Service;

@Service
public class NecesidadesService {
  private final NecesidadesAdapter necesidadesAdapter;

  public NecesidadesService(
      NecesidadesAdapter necesidadesAdapter
  ) {
    this.necesidadesAdapter = necesidadesAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public NecesidadDTO crearNecesidad(NecesidadCreateDTO dto) {
    return necesidadesAdapter.crearNecesidad(dto);
  }

  public NecesidadPageDTO obtenerNecesidadesPorBeneficiario(int page, int size) {
    return necesidadesAdapter.obtenerNecesidadesPorBeneficiario(page, size);
  }
}