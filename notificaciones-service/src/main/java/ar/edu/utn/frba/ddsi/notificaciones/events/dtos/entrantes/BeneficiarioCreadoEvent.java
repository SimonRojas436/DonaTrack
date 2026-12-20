package ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes;

import java.util.List;

public record BeneficiarioCreadoEvent(
    String beneficiarioId,
    String usuarioId,
    String razonSocial,
    String direccion,
    String email,
    String telefono,
    List<String> correosRepresentantes
) {}
