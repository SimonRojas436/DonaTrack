package ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record BeneficiarioCreateRequest(

    @NotBlank(message = "La razón social es obligatoria")
    String razonSocial,

    String telefono,

    @NotBlank(message = "El email institucional es obligatorio")
    @Email(message = "El formato de email no es válido")
    String email,

    @NotBlank(message = "La descripcion es obligatoria")
    String descripcion,

    @NotBlank(message = "La foto es obligatoria")
    String urlFoto,

    @NotBlank(message = "La dirección es obligatoria")
    String direccion,

    @NotNull(message = "La latitud es obligatoria")
    Double latitud,

    @NotNull(message = "La longitud es obligatoria")
    Double longitud,

    @NotEmpty(message = "Debe registrar al menos un correo electrónico de contacto")
    List<@NotBlank @Email(message = "Formato de correo no válido") String> correosRepresentantes
) {}
