package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.DonacionPageDTO;
import java.util.List;

public interface DonacionesAdapter {

  DonacionDTO crearDonacion(DonacionCreateDTO dto);

  DonacionPageDTO obtenerDonacionesPorDonante(String estado, String categoriaId, String subcategoriaId, int page, int size);

  DonacionPageDTO obtenerDonacionesAsignadasPorBeneficiario(String estado, String categoriaId, String subcategoriaId, int page, int size);

  DonacionPageDTO obtenerDonacionesVencidas(int page, int size);

  List<DonacionDTO> obtenerDonacionesSegmentadas();

  List<DonacionDTO> obtenerDonacionesFallidas();

  List<DonacionDTO> obtenerDonacionesEntregadasRecientes();

  void vencerDonacion(String donacionId);

  void replanificarDonacion(String donacionId);
}
