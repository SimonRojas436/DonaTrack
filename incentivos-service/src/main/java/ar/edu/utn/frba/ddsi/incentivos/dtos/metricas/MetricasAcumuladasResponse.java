package ar.edu.utn.frba.ddsi.incentivos.dtos.metricas;

public record MetricasAcumuladasResponse(
    String donanteId,
    int totalHistoricoDonaciones,
    int totalBeneficiariosAyudados
) {}
