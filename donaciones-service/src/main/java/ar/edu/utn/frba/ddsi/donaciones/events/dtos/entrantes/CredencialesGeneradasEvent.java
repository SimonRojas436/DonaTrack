package ar.edu.utn.frba.ddsi.donaciones.events.dtos.entrantes;

public record CredencialesGeneradasEvent(
    String donanteId,
    String usuarioId,
    String nombre,
    String email,
    String telefono,
    String passwordTemporal
) {}
