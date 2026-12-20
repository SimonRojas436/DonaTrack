package ar.edu.utn.frba.ddsi.frontend.adapters.logisticaServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregaEntregadaDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.EntregasBeneficiarioDTO;
import java.util.List;

public interface EntregasAdapter {

  List<EntregaDTO> obtenerEntregasEnTrasladoPorDonante(String donanteId);

  List<EntregaDTO> obtenerEntregasEnTrasladoPorBeneficiario(String beneficiarioId);

  List<EntregasBeneficiarioDTO> obtenerEntregasEntregadasPorBeneficiario(int limit);

  void registrarExitoEntregaPorId(String entregaId, EntregaEntregadaDTO entregaEntregadaDTO);

  void registrarExitoEntregaPorDonacionId(String donacionId, EntregaEntregadaDTO entregaEntregadaDTO);

  EntregaDTO obtenerEntregaPorDonacionId(String donacionId);
}
