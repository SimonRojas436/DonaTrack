package ar.edu.utn.frba.ddsi.frontend.dtos.rankings;

public record DonanteRankingDTO(
    String donanteId,
    String nombreDonante,
    int cantidadMisiones,
    int posicion
) {}
