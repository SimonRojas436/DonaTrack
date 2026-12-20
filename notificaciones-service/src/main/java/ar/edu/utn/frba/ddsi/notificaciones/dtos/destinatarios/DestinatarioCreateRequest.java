package ar.edu.utn.frba.ddsi.notificaciones.dtos.destinatarios;

import ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto.TipoContacto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public record DestinatarioCreateRequest(

    @NotBlank(message = "El ID compartido de donaciones es obligatorio.")
    String id,

    String usuarioId,

    @NotBlank(message = "El nombre del destinatario no puede estar vacío.")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres.")
    String destinatario,

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El formato de email no es válido")
    String email,

    String telefono,

    @NotNull(message = "El medio de contacto predeterminado es obligatorio")
    TipoContacto tipoContactoPredeterminado,

    List<@Email(message = "Formato de correo no válido") String> correosRepresentantes
) {}
