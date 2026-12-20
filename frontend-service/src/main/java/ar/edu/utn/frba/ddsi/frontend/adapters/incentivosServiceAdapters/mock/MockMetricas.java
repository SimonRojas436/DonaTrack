package ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.incentivosServiceAdapters.MetricasAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.metricas.MetricasAcumuladasDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.metricas.MetricasMensualesDTO;
import java.time.YearMonth;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("test")
public class MockMetricas implements MetricasAdapter {

  @Override
  public MetricasMensualesDTO obtenerMetricasActuales() {
    return new MetricasMensualesDTO(
        "mock-donante-id",
        YearMonth.now(),
        5,
        3
    );
  }

  @Override
  public MetricasAcumuladasDTO obtenerMetricasAcumuladas() {
    return new MetricasAcumuladasDTO(
        "mock-donante-id",
        42,
        15
    );
  }

  @Override
  public List<MetricasMensualesDTO> obtenerHistorialMetricas() {
    YearMonth actual = YearMonth.now();
    return List.of(
        new MetricasMensualesDTO("mock-donante-id", actual.minusMonths(3), 2, 1),
        new MetricasMensualesDTO("mock-donante-id", actual.minusMonths(2), 4, 2),
        new MetricasMensualesDTO("mock-donante-id", actual.minusMonths(1), 3, 2),
        new MetricasMensualesDTO("mock-donante-id", actual, 5, 3)
    );
  }
}
