package ar.edu.utn.frba.ddsi.donaciones.dtos.subcategorias;

import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.UnidadMedida;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SubcategoriaCreateRequest(

    @NotBlank(message = "El nombre de la subcategoría es obligatorio")
    String nombre,

    @NotNull(message = "El ID de la categoría es obligatorio")
    String categoriaId,

    @NotNull(message = "La unidad de medida es obligatoria")
    UnidadMedida unidadMedida,

    boolean perecedera
) {}
