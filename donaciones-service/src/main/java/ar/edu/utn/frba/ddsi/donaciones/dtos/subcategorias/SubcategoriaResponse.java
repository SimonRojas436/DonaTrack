package ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias;

import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.UnidadMedida;

public record SubcategoriaResponse(
    String id,
    String nombre,
    String categoria,
    UnidadMedida unidadMedida,
    boolean perecedera
) {}