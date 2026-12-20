package ar.edu.utn.frba.ddsi.logistica.dtos.camiones;

public record EstadoFlotaResponse(
    long cantidadTotalCamiones,
    long cantidadCamionesDisponibles,
    long cantidadCamionesNoDisponibles
) {}
