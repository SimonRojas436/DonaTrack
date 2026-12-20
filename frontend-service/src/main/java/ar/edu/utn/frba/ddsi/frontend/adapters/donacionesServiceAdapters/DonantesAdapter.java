package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteHumanoCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteJuridicoCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteProfileDTO;
import java.util.Optional;

public interface DonantesAdapter {

  default void verificarDisponibilidad() {}

  Optional<DonanteDTO> obtenerDonantePorEmail(String email);

  DonanteProfileDTO obtenerPerfilDonante(String usuarioId);

  DonanteDTO crearDonanteHumano(String usuarioId, DonanteHumanoCreateDTO dto);

  DonanteDTO crearDonanteJuridico(String usuarioId, DonanteJuridicoCreateDTO dto);
}
