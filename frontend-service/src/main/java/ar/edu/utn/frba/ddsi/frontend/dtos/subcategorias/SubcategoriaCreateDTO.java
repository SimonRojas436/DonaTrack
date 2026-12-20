package ar.edu.utn.frba.ddsi.frontend.dtos.subcategorias;

public record SubcategoriaCreateDTO(
    String nombre,
    String categoriaId,
    String unidadMedida,
    Boolean perecedera
) {}
