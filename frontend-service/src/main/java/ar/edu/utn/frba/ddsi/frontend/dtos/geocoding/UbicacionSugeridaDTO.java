package ar.edu.utn.frba.ddsi.frontend.dtos.geocoding;

public record UbicacionSugeridaDTO(
    String direccionFormateada,
    Double latitud,
    Double longitud
) {
}
