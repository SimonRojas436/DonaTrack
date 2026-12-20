package ar.edu.utn.frba.ddsi.frontend.dtos.donaciones.bienes;

public record BienDTO(
    String nombre,
    String descripcion,
    String marca,
    String fechaDeVencimiento,
    String estado,
    int cantidad,
    double pesoKg,
    double volumenM3,
    String unidadMedida,
    String urlFoto,
    String subcategoriaId,
    boolean perecedera
) {}
