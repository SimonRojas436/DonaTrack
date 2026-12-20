package ar.edu.utn.frba.ddsi.incentivos.services;

import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.CategoriaDonanteResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.DonanteCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.DonanteResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.insignias.InsigniaResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.metricas.MetricasAcumuladasResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.metricas.MetricasMensualesResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.SecuenciaMisionesResponse;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.CredencialesGeneradasEvent;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.DonanteCreadoEvent;
import java.util.List;

public interface DonantesService {

  DonanteResponse crearDonante(DonanteCreateRequest req);

  void crearDonante(DonanteCreadoEvent event);

  MetricasMensualesResponse obtenerMetricasActualesPorUsuarioId(String usuarioId);

  MetricasAcumuladasResponse obtenerMetricasAcumuladasPorUsuarioId(String usuarioId);

  List<MisionResponse> obtenerMisionesCompletadasPorUsuarioId(String usuarioId);

  SecuenciaMisionesResponse obtenerSecuenciaMisionesPorUsuarioId(String usuarioId);

  List<InsigniaResponse> obtenerInsigniasObtenidasPorUsuarioId(String usuarioId);

  CategoriaDonanteResponse obtenerCategoriaDonantePorUsuarioId(String usuarioId);

  List<MetricasMensualesResponse> obtenerHistorialMetricasPorUsuarioId(String usuarioId);
}
