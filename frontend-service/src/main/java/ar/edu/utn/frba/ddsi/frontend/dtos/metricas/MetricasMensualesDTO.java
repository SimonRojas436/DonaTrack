package ar.edu.utn.frba.ddsi.frontend.dtos.metricas;

import java.time.YearMonth;

public record MetricasMensualesDTO(
    String donanteId,
    YearMonth periodo,
    int cantidadDonaciones,
    int cantidadBeneficiariosAyudados
) {}
