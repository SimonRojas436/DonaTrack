package ar.edu.utn.frba.ddsi.donaciones.services;

import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.DonacionSegmentadaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.graphql.DonacionFilterInput;
import ar.edu.utn.frba.ddsi.donaciones.dtos.graphql.DonacionGqlResponse;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DonacionesSegmentadasService {

  void ejecutarAlgoritmos();

  List<DonacionSegmentadaResponse> obtenerDonacionesSegmentadas();

  Page<DonacionSegmentadaResponse> obtenerDonacionesSegmentadasVencidas(Pageable pageable);

  Page<DonacionSegmentadaResponse> obtenerDonacionesSegmentadasFallidas(Pageable pageable);

  List<DonacionSegmentadaResponse> obtenerDonacionesSegmentadasEntregadasRecientes();

  void registrarDonacionPreparadaPorId(String donacionId);

  void registrarDonacionInicioTrasladoPorId(String donacionId, String urlMapa);

  void registrarDonacionExitosaPorId(String donacionId, LocalDateTime fechaHora, String camionPatente);

  void registrarDonacionFallidaPorId(String donacionId, String motivo);

  void registrarVencimientoDonacionSegmentadaPorId(String donacionId);

  void registrarEnDepositoDonacionSegmentadaPorId(String donacionId);

  List<DonacionGqlResponse> buscarDonacionesConFiltros(DonacionFilterInput filter, Integer limit);

  DonacionGqlResponse obtenerDonacionGraphQLPorId(String id);
}
