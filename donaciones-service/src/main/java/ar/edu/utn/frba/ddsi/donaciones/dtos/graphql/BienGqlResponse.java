package ar.edu.utn.frba.ddsi.donaciones.dtos.graphql;

public record BienGqlResponse(
    String nombre,
    String descripcion,
    String marca,
    String fechaVencimiento,
    String estado,
    int cantidad,
    double pesoKg,
    double volumenM3,
    String unidadMedida,
    String urlFoto,
    String subcategoriaId,
    boolean perecedera
) {}
