package ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios;

public record BeneficiarioDTO(
    String id,
    String razonSocial,
    String direccion,
    double latitud,
    double longitud,
    String descripcion,
    String urlFoto
) {}
