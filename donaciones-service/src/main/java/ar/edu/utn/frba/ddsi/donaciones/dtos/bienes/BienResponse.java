package ar.edu.utn.frba.ddsi.donaciones.dtos.bienes;

import ar.edu.utn.frba.ddsi.donaciones.entities.bienes.EstadoBien;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.UnidadMedida;
import java.time.LocalDate;

public record BienResponse(
    String nombre,
    String descripcion,
    String marca,
    LocalDate fechaVencimiento,
    EstadoBien estado,
    int cantidad,
    double pesoKg,
    double volumenM3,
    UnidadMedida unidadMedida,
    String urlFoto,
    String subcategoriaId,
    boolean perecedera
) {}