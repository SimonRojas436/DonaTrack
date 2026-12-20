package ar.edu.utn.frba.ddsi.autenticacion.events.dtos.entrantes;

public record DonanteImportadoEvent(
    String donanteId,
    String tipoPersona,
    String tipoDocumento,
    String documento,
    String nombre,
    String email,
    String telefono
) {}
