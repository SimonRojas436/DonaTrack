package ar.edu.utn.frba.ddsi.frontend.dtos.necesidades;

public record NecesidadDTO(
    String id,
    String beneficiario,
    String descripcion,
    String subcategoria,
    String unidadMedida,
    int cantidadRequerida,
    int cantidadAsignada,
    double porcentajeCobertura,
    boolean satisfecha,
    String fechaCreacion,
    int periodo,
    String tipo
) {}
