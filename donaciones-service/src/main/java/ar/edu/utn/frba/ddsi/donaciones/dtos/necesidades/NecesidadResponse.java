package ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.TipoNecesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.UnidadMedida;
import java.time.LocalDate;

public record NecesidadResponse(
    String id,
    String beneficiario,
    String descripcion,
    String subcategoria,
    UnidadMedida unidadMedida,
    int cantidadRequerida,
    int cantidadAsignada,
    double porcentajeCobertura,
    boolean satisfecha,
    LocalDate fechaCreacion,
    int periodo,
    TipoNecesidad tipo
) {}