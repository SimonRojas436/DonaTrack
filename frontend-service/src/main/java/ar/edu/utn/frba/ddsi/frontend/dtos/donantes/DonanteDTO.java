package ar.edu.utn.frba.ddsi.frontend.dtos.donantes;

public record DonanteDTO(
    String id,
    String tipoPersona,
    String nombre,
    String tipoDocumento,
    String documento,
    String email
) {}
