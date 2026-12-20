package ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CredencialesGeneradasEvent(
    String donanteId,
    String usuarioId,
    String nombre,
    String email,
    String telefono,
    String passwordTemporal
) {}
