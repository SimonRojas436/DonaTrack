package ar.edu.utn.frba.ddsi.donaciones.dtos.graphql;

import java.util.List;

public record DonacionGqlResponse(
    String id,
    String donacionTotalId,
    String donanteId,
    String subcategoria,
    String categoria,
    String estado,
    List<BienGqlResponse> bienes,
    List<CambioEstadoGqlResponse> cambiosEstado,
    String fechaHoraCreacion,
    String fechaAsignacion,
    String necesidadSatisfechaId,
    String entidadBeneficiaria
) {}
