package ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.estados;

public record CambioEstadoDTO(
    String id,
    String estado,
    String motivo,
    String fecha
) {}
