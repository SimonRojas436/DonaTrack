package ar.edu.utn.frba.ddsi.donaciones.dtos.categorias;

import jakarta.validation.constraints.NotBlank;

public record CategoriaCreateRequest(

    @NotBlank(message = "El nombre de la categoría es obligatorio")
    String nombre
) {}