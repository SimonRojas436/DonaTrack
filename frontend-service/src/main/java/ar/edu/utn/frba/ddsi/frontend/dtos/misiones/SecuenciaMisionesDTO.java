package ar.edu.utn.frba.ddsi.frontend.dtos.misiones;

public record SecuenciaMisionesDTO(
    MisionDTO misionAnterior,
    MisionProgresoDTO misionActual,
    MisionDTO misionSiguiente
) {}
