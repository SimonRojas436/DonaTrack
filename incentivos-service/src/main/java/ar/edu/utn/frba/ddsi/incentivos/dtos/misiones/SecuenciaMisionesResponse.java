package ar.edu.utn.frba.ddsi.incentivos.dtos.misiones;

public record SecuenciaMisionesResponse(
    MisionResponse misionAnterior,
    MisionProgresoResponse misionActual,
    MisionResponse misionSiguiente
) {}
