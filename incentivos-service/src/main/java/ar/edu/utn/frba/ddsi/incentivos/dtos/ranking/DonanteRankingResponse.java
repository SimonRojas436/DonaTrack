package ar.edu.utn.frba.ddsi.incentivos.dtos.ranking;

public record DonanteRankingResponse(
    String donanteId,
    String nombreDonante,
    int cantidadMisiones,
    int posicion
) {}
