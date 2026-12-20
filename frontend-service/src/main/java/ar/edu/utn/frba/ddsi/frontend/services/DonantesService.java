package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.DonantesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteProfileDTO;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class DonantesService {
  private final DonantesAdapter donantesAdapter;

  public DonantesService(
      DonantesAdapter donantesAdapter
  ) {
    this.donantesAdapter = donantesAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public Optional<DonanteDTO> obtenerDonantePorEmail(String email) {
    return donantesAdapter.obtenerDonantePorEmail(email);
  }

  public DonanteProfileDTO obtenerPerfilDonante(String usuarioId) {
    return donantesAdapter.obtenerPerfilDonante(usuarioId);
  }
}
