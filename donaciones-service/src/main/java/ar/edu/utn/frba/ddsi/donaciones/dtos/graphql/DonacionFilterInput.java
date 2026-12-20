package ar.edu.utn.frba.ddsi.donaciones.dtos.graphql;

public record DonacionFilterInput(
    String estado,
    String categoriaId,
    String subcategoriaId,
    String donanteId,
    String beneficiarioId,
    String fechaDesde,
    String fechaHasta
) {}
