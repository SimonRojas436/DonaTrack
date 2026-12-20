package ar.edu.utn.frba.ddsi.frontend.dtos.donaciones;

import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.bienes.BienDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.estados.CambioEstadoDTO;
import java.util.List;

public record DonacionDTO(
    String id,
    String donacionTotalId,
    String subcategoria,
    String categoria,
    List<BienDTO> bienes,
    String estado,
    List<CambioEstadoDTO> cambiosEstado,
    String fechaHoraCreacion,
    String fechaAsignacion,
    String necesidadSatisfechaId,
    String entidadBeneficiaria
) {}
