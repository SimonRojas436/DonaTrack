package ar.edu.utn.frba.ddsi.frontend.dtos.categoriasDonante;

import ar.edu.utn.frba.ddsi.frontend.dtos.misiones.MisionDTO;
import java.util.List;

public record CategoriaDonanteDTO(
    String id,
    String descripcion,
    List<MisionDTO> misiones,
    String siguienteCategoriaId,
    String siguienteCategoriaDescripcion,
    int donacionesRealizadas,
    int donacionesParaSiguienteNivel
) {}
