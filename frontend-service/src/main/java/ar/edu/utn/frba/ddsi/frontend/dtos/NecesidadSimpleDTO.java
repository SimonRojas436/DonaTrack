package ar.edu.utn.frba.ddsi.frontend.dtos;

public record   NecesidadSimpleDTO(
    String descripcion,
    String subcategoria,
    int cantidadRequerida,
    String tipo
) {}
