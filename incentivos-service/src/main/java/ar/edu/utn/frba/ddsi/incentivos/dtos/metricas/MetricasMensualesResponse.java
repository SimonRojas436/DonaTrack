package ar.edu.utn.frba.ddsi.incentivos.dtos.metricas;

import java.time.YearMonth;

public record MetricasMensualesResponse(
    String donanteId,
    YearMonth periodo,
    int cantidadDonaciones,
    int cantidadBeneficiariosAyudados
) {}
