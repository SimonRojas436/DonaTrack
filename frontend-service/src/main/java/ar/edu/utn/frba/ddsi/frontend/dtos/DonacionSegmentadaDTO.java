package ar.edu.utn.frba.ddsi.frontend.dtos;

import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.bienes.BienDTO;
import java.util.List;

public record DonacionSegmentadaDTO(
    String id,
    String donacionTotalId,
    String necesidadSatisfechaId,
    String idSubcategoria,
    List<BienDTO> bienes,
    String estado,
    Double latitud,
    Double longitud,
    String nombreEntidad
) {}
