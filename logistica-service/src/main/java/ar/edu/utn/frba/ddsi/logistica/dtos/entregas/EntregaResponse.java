package ar.edu.utn.frba.ddsi.logistica.dtos.entregas;

import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionResponse;
import ar.edu.utn.frba.ddsi.logistica.dtos.lugares.DestinoDTO;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.EstadoEntrega;
import java.util.List;

public record EntregaResponse(
    String id,
    String donacionId,
    String donanteId,
    DestinoDTO destino,
    EstadoEntrega estadoEntrega,
    double pesoKg,
    double volumenM3,
    CamionResponse camion,
    List<String> urlFotos
) {}
