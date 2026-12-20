package ar.edu.utn.frba.ddsi.incentivos.mappers;

import ar.edu.utn.frba.ddsi.incentivos.dtos.donaciones.DonacionResponse;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.Donacion;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DonacionMapper {

  @Mapping(target = "id", source = "request.donacionId")
  @Mapping(target = "donante", source = "donante")
  @Mapping(target = "beneficiarioId", source = "request.beneficiarioId")
  @Mapping(target = "categoria", source = "request.categoria")
  @Mapping(target = "cantidadBienes", source = "request.cantidadBienes")
  @Mapping(target = "exitosa", source = "request.exitosa")
  @Mapping(target = "fechaHoraCreacion", source = "request.fechaHoraEventoDonacion")
  @Mapping(target = "fechaHoraEntrega", expression = "java(request.exitosa() ? request.fechaHoraEventoDonacion() : null)")
  Donacion toEntity(EventoDonacion request, Donante donante);

  @Mapping(target = "id", source = "donacion.id")
  @Mapping(target = "donanteId", source = "donacion.donante.id")
  @Mapping(target = "beneficiarioId", source = "donacion.beneficiarioId")
  @Mapping(target = "categoria", source = "donacion.categoria")
  @Mapping(target = "cantidadBienes", source = "donacion.cantidadBienes")
  @Mapping(target = "exitosa", source = "donacion.exitosa")
  @Mapping(target = "fechaHoraCreacion", source = "donacion.fechaHoraCreacion")
  @Mapping(target = "fechaHoraEntrega", source = "donacion.fechaHoraEntrega")
  DonacionResponse toResponse(Donacion donacion);
}
