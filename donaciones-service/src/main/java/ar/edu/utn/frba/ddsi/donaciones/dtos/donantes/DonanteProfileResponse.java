package ar.edu.utn.frba.ddsi.donaciones.dtos.donantes;

public record DonanteProfileResponse(
    String id, // Representa el donanteId
    String usuarioId, // ID proveniente de autenticación
    String nombre,
    String email
) {}
