package ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias;

public record SubcategoriaDTO(
    String id,
    String nombre,
    String categoria,
    String unidadMedida,
    Boolean perecedera
) {}
