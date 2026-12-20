package ar.edu.utn.frba.ddsi.logistica.dtos.entregas;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record EntregaTrasladoBatchRequest(

    @NotBlank(message = "La patente del camión es obligatoria")
    String patenteCamion,

    @NotEmpty(message = "Debe especificar al menos un ID de entrega para iniciar ruta")
    List<String> entregaIds
) {}
