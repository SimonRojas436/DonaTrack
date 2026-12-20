package ar.edu.utn.frba.ddsi.frontend.dtos.entregas;

import java.util.List;

public record EntregasBeneficiarioDTO (
    String beneficiarioId,
    List<EntregaDTO> entregas
) {}
