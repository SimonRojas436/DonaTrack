package ar.edu.utn.frba.ddsi.frontend.dtos.entregas.destinos;

public record UbicacionDTO(
    Double latitud,
    Double longitud,
    String direccion
) {}
