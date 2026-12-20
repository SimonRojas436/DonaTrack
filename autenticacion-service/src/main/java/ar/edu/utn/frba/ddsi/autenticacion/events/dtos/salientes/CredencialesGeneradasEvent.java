package ar.edu.utn.frba.ddsi.autenticacion.events.dtos.salientes;

public record CredencialesGeneradasEvent(
    String donanteId,
    String usuarioId,
    String nombre,
    String email,
    String telefono,
    String passwordTemporal
) {}
