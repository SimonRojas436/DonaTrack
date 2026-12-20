package ar.edu.utn.frba.ddsi.frontend.dtos.camiones;

public record CamionDTO (
    String id,
    String patente,
    double capacidadCargaKg,
    double capacidadVolumenM3,
    double alturaM,
    boolean disponible,
    Double latitudActual,
    Double longitudActual,
    String fechaUltimaActualizacion
) {}
