package ar.edu.utn.frba.ddsi.frontend.dtos.donantes;

public record DonanteProfileDTO(
    String id, // Representa el donanteId
    String usuarioId, // ID proveniente de autenticación
    String nombre,
    String email
) {}
