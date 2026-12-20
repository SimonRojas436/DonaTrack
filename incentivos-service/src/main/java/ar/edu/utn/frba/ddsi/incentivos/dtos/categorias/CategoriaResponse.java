package ar.edu.utn.frba.ddsi.incentivos.dtos.categorias;

import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionResponse;
import java.util.List;

public record CategoriaResponse(
    String id,
    String descripcion,
    List<MisionResponse> misiones,
    String siguienteCategoriaId
) {}
