package ar.edu.utn.frba.ddsi.incentivos.dtos.donantes;

import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionResponse;
import java.util.List;

public record CategoriaDonanteResponse(
    String id,
    String descripcion,
    List<MisionResponse> misiones,
    String siguienteCategoriaId,
    String siguienteCategoriaDescripcion,
    int donacionesRealizadas,
    int donacionesParaSiguienteNivel
) {}
