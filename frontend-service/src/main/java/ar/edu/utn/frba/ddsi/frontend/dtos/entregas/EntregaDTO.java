package ar.edu.utn.frba.ddsi.frontend.dtos.entregas;

import ar.edu.utn.frba.ddsi.frontend.dtos.camiones.CamionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.entregas.destinos.DestinoDTO;
import java.util.List;

public record EntregaDTO(
    String id,
    String donacionId,
    String donanteId,
    DestinoDTO destino,
    String estadoEntrega,
    double pesoKg,
    double volumenM3,
    CamionDTO camion,
    List<String> urlFotos
) {}
