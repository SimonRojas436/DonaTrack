package ar.edu.utn.frba.ddsi.logistica.dtos.camiones;

import java.time.LocalDateTime;

public record CamionResponse(
    String id,
    String patente,
    double capacidadCargaKg,
    double capacidadVolumenM3,
    double alturaM,
    boolean disponible,
    Double latitudActual,
    Double longitudActual,
    LocalDateTime fechaUltimaActualizacion
) {}
