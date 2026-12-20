package ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios;

public record BeneficiarioProfileDTO(
    String id, // Representa el beneficiarioId
    String usuarioId, // ID proveniente de autenticación
    String razonSocial,
    String direccion
) {}
