package ar.edu.utn.frba.ddsi.donaciones.dtos.categorias;

import jakarta.validation.constraints.NotBlank;

public record CategoriaUpdateRequest(

    @NotBlank(message = "El nombre de la categoría es obligatorio")
    String nombre
) {}
