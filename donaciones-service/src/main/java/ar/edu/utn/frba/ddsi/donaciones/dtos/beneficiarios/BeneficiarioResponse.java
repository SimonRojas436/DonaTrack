package ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios;

public record BeneficiarioResponse(
    String id,
    String razonSocial,
    String direccion,
    double latitud,
    double longitud,
    String descripcion,
    String urlFoto
) {}
