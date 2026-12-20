package ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios;

public record BeneficiarioProfileResponse(
    String id, // Representa el beneficiarioId
    String usuarioId, // ID proveniente de autenticación
    String razonSocial,
    String direccion
) {}
