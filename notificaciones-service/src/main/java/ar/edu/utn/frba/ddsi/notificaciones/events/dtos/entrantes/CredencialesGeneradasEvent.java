package ar.edu.utn.frba.ddsi.notificaciones.events.dtos.entrantes;

public record CredencialesGeneradasEvent(
    String donanteId,
    String usuarioId,
    String nombre,
    String email,
    String telefono,
    String passwordTemporal
) {}


