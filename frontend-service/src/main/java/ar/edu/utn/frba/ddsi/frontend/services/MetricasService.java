package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.MetricasAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.metricas.MetricasAcumuladasDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.metricas.MetricasMensualesDTO;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MetricasService {
  private final MetricasAdapter metricasAdapter;

  public MetricasService(
      MetricasAdapter metricasAdapter
  ) {
    this.metricasAdapter = metricasAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public MetricasMensualesDTO obtenerMetricasActuales() {
    return metricasAdapter.obtenerMetricasActuales();
  }

  public MetricasAcumuladasDTO obtenerMetricasAcumuladas() {
    return metricasAdapter.obtenerMetricasAcumuladas();
  }

  public List<MetricasMensualesDTO> obtenerHistorialMetricas() {
    return metricasAdapter.obtenerHistorialMetricas();
  }
}
