package ar.edu.utn.frba.ddsi.donaciones.dtos.graphql;

public record CambioEstadoGqlResponse(
    String id,
    String estado,
    String motivo,
    String fecha
) {}
