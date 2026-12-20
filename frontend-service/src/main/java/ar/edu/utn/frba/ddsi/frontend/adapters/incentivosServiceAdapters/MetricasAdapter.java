package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.metricas.MetricasAcumuladasDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.metricas.MetricasMensualesDTO;
import java.util.List;

public interface MetricasAdapter {

  MetricasMensualesDTO obtenerMetricasActuales();
  MetricasAcumuladasDTO obtenerMetricasAcumuladas();
  List<MetricasMensualesDTO> obtenerHistorialMetricas();
}
