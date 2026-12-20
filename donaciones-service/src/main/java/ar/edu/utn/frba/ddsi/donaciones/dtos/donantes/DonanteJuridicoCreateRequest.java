package ar.edu.utn.frba.ddsi.donaciones.dtos.donantes;

import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoDocumento;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoJuridico;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public record DonanteJuridicoCreateRequest(

    @NotBlank(message = "La razón social es obligatoria")
    @Size(max = 100, message = "La razón social no puede superar los 100 caracteres")
    String razonSocial,

    @NotNull(message = "El tipo de documento es obligatorio")
    TipoDocumento tipoDocumento,

    @NotBlank(message = "El número de documento (CUIT) es obligatorio")
    @Size(min = 11, max = 20, message = "El documento de una persona jurídica debe tener entre 11 y 20 caracteres")
    String documento,

    @NotNull(message = "El tipo jurídico es obligatorio")
    TipoJuridico tipoJuridico,

    @NotBlank(message = "El rubro es obligatorio")
    String rubro,

    @NotBlank(message = "La dirección es obligatoria")
    String direccion,

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El formato de email no es válido")
    String email,

    String telefono,

    @NotNull(message = "El medio de contacto predeterminado es obligatorio")
    String medioContactoPredeterminado,

    List<@NotBlank @Email(message = "Formato de correo no válido") String> correosRepresentantes
) {}
