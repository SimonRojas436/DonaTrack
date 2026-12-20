package ar.edu.utn.frba.ddsi.logistica.dtos.entregas;

import java.util.List;

public record EntregaEntregadaRequest(
    List<String> urlFotos
) {}
