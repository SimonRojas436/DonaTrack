package ar.edu.utn.frba.ddsi.logistica.dtos.entregas;

import ar.edu.utn.frba.ddsi.logistica.dtos.lugares.DestinoDTO;

public record EntregaCreateRequest(
    String donacionId,
    String donanteId,
    DestinoDTO destino,
    double pesoKg,
    double volumenM3
) {}
