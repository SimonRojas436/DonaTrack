package ar.edu.utn.frba.ddsi.logistica.services;

import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaTrasladoBatchRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaEntregadaRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaFallidaRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregaResponse;
import ar.edu.utn.frba.ddsi.logistica.dtos.entregas.EntregasBeneficiarioResponse;
import java.util.List;

public interface EntregasService {

  EntregaResponse crearEntrega(EntregaCreateRequest req);

  EntregaResponse obtenerEntregaPorId(String entregaId);

  List<EntregaResponse> obtenerEntregas();

  List<EntregaResponse> obtenerEntregasEnTrasladoPorDonante(String donanteId);

  List<EntregaResponse> obtenerEntregasEnTrasladoPorBeneficiario(String beneficiarioId);

  List<EntregasBeneficiarioResponse> obtenerEntregasPorBeneficiario(int limit);

  void registrarTrasladoEntregas(EntregaTrasladoBatchRequest req);

  void registrarExitoEntregaPorId(String entregaId, EntregaEntregadaRequest req);

  void registrarFalloEntregaPorId(String entregaId, EntregaFallidaRequest req);

  void registrarExitoEntregaPorDonacionId(String donacionId, EntregaEntregadaRequest req);

  EntregaResponse obtenerEntregaPorDonacionId(String donacionId);
}