package ar.edu.utn.frba.ddsi.incentivos.dtos.categorias;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record CategoriaCreateRequest(

    @NotBlank(message = "La descripción de la categoría es obligatoria")
    String descripcion,

    @NotEmpty(message = "La categoría debe contener al menos una misión")
    List<String> misionesIds,

    String siguienteCategoriaId
) {}
