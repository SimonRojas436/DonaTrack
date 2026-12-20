package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.DonacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionPageDTO;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DonacionesService {
  private final DonacionesAdapter donacionesAdapter;

  public DonacionesService(
      DonacionesAdapter donacionesAdapter
  ) {
    this.donacionesAdapter = donacionesAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public DonacionDTO crearDonacion(DonacionCreateDTO dto) {
    return donacionesAdapter.crearDonacion(dto);
  }

  public DonacionPageDTO obtenerDonacionesPorDonante(String estado, String categoriaId, String subcategoriaId, int page, int size) {
    return donacionesAdapter.obtenerDonacionesPorDonante(estado, categoriaId, subcategoriaId, page, size);
  }

  public DonacionPageDTO obtenerDonacionesAsignadasPorBeneficiario(String estado, String categoriaId, String subcategoriaId, int page, int size) {
    return donacionesAdapter.obtenerDonacionesAsignadasPorBeneficiario(estado, categoriaId, subcategoriaId, page, size);
  }

  public DonacionPageDTO obtenerDonacionesVencidas(int page, int size) {
    return donacionesAdapter.obtenerDonacionesVencidas(page, size);
  }

  public List<DonacionDTO> obtenerDonacionesSegmentadas() {
    return donacionesAdapter.obtenerDonacionesSegmentadas();
  }

  public List<DonacionDTO> obtenerDonacionesFallidas() {
    return donacionesAdapter.obtenerDonacionesFallidas();
  }

  public List<DonacionDTO> obtenerDonacionesEntregadasRecientes() {
    return donacionesAdapter.obtenerDonacionesEntregadasRecientes();
  }

  public void vencerDonacion(String donacionId) {
    donacionesAdapter.vencerDonacion(donacionId);
  }

  public void replanificarDonacion(String donacionId) {
    donacionesAdapter.replanificarDonacion(donacionId);
  }
}
