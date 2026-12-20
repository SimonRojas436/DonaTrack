package ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.cambioEstado;

import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import java.time.LocalDate;

public record CambioEstadoDonacionResponse(
    String id,
    EstadoDonacion estado,
    String motivo,
    LocalDate fecha
) {}