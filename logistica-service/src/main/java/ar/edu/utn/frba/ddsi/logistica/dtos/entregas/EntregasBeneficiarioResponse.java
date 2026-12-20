package ar.edu.utn.frba.ddsi.logistica.dtos.entregas;

import java.util.List;

public record EntregasBeneficiarioResponse(
    String beneficiarioId,
    List<EntregaResponse> entregas
) {}
