package ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas;

import ar.edu.utn.frba.ddsi.donaciones.dtos.bienes.BienResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.cambioEstado.CambioEstadoDonacionResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record DonacionSegmentadaResponse(
    String id,
    String donacionTotalId,
    String subcategoria,
    String categoria,
    List<BienResponse> bienes,
    EstadoDonacion estado,
    List<CambioEstadoDonacionResponse> cambiosEstado,
    LocalDateTime fechaHoraCreacion,
    LocalDate fechaAsignacion,
    String necesidadSatisfechaId,
    String entidadBeneficiaria
) {}
