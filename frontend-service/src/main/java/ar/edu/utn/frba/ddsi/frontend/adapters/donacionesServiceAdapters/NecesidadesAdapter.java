package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.necesidades.NecesidadPageDTO;

public interface NecesidadesAdapter {

  NecesidadDTO crearNecesidad(NecesidadCreateDTO dto);

  NecesidadPageDTO obtenerNecesidadesPorBeneficiario(int page, int size);
}
