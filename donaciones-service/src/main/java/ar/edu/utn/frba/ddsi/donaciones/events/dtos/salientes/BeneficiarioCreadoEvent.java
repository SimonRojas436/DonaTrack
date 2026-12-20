package ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes;

import java.util.List;

public record BeneficiarioCreadoEvent(
    String beneficiarioId,
    String usuarioId,
    String razonSocial,
    String direccion,
    String telefono,
    String email,
    List<String> correosRepresentantes
) {}
