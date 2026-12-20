package ar.edu.utn.frba.ddsi.notificaciones.dtos.destinatarios;

import ar.edu.utn.frba.ddsi.notificaciones.dtos.mediosContacto.MedioContactoDTO;
import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.TipoContacto;
import java.util.List;

public record DestinatarioResponse(
    String id,
    String usuarioId,
    String nombre,
    String email,
    String telefono,
    TipoContacto tipoContactoPredeterminado,
    List<MedioContactoDTO> mediosContactoAdicionales
) {}
