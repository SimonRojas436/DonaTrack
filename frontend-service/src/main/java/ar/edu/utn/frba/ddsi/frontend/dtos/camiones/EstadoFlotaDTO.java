package ar.edu.utn.frba.ddsi.frontend.dtos.camiones;

public record EstadoFlotaDTO(
    long cantidadTotalCamiones,
    long cantidadCamionesDisponibles,
    long cantidadCamionesNoDisponibles
) {}
