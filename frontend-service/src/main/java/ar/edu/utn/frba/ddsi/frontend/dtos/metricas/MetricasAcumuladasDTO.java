package ar.edu.utn.frba.ddsi.frontend.dtos.metricas;

public record MetricasAcumuladasDTO(
    String donanteId,
    int totalHistoricoDonaciones,
    int totalBeneficiariosAyudados
) {}
