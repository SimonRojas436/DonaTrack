package ar.edu.utn.frba.ddsi.logistica.dtos.lugares;

public record UbicacionDTO(
    double latitud,
    double longitud,
    String direccion
) {}