package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.logisticaServiceAdapters.EntregasAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregaEntregadaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregasBeneficiarioDTO;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EntregasService {
  private final EntregasAdapter entregasAdapter;

  public EntregasService(
      EntregasAdapter entregasAdapter
  ) {
    this.entregasAdapter = entregasAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public List<EntregaDTO> obtenerEntregasEnTrasladoPorDonante(String donanteId) {
    return entregasAdapter.obtenerEntregasEnTrasladoPorDonante(donanteId);
  }

  public List<EntregaDTO> obtenerEntregasEnTrasladoPorBeneficiario(String beneficiarioId) {
    return entregasAdapter.obtenerEntregasEnTrasladoPorBeneficiario(beneficiarioId);
  }

  public List<EntregasBeneficiarioDTO> obtenerEntregasEntregadasPorBeneficiario(int limit) {
    return entregasAdapter.obtenerEntregasEntregadasPorBeneficiario(limit);
  }

  public void registrarExitoEntregaPorId(String entregaId, EntregaEntregadaDTO entregaEntregadaDTO) {
    entregasAdapter.registrarExitoEntregaPorId(entregaId, entregaEntregadaDTO);
  }

  public void registrarExitoEntregaPorDonacionId(String donacionId, EntregaEntregadaDTO entregaEntregadaDTO) {
    entregasAdapter.registrarExitoEntregaPorDonacionId(donacionId, entregaEntregadaDTO);
  }

  public EntregaDTO obtenerEntregaPorDonacionId(String donacionId) {
    return entregasAdapter.obtenerEntregaPorDonacionId(donacionId);
  }
}
