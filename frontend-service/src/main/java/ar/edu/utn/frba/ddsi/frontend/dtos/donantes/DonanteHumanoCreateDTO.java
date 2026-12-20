package ar.edu.utn.frba.ddsi.frontend.dtos.donantes;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record DonanteHumanoCreateDTO(

  @NotBlank(message = "El nombre es obligatorio")
  @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
  String nombre,

  @NotNull(message = "La fechaHora de nacimiento es obligatoria")
  @Past(message = "La fechaHora de nacimiento debe ser una fechaHora pasada")
  LocalDate fechaDeNacimiento,

  @NotNull(message = "El tipo de documento es obligatorio")
  String tipoDocumento,

  @NotBlank(message = "El número de documento es obligatorio")
  @Size(min = 6, max = 20, message = "El documento debe tener entre 6 y 20 caracteres")
  String documento,

  @NotNull(message = "El género es obligatorio")
  String genero,

  @NotBlank(message = "La dirección es obligatoria")
  String direccion,

  @NotBlank(message = "El email es obligatorio")
  @Email(message = "El formato de email no es válido")
  String email,

  String telefono,

  @NotNull(message = "El medio de contacto predeterminado es obligatorio")
  String medioContactoPredeterminado
) {}
