package ar.edu.utn.frba.ddsi.logistica.mappers;

import ar.edu.utn.frba.ddsi.logistica.dtos.rutas.RutaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.rutas.RutaResponse;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Parada;
import ar.edu.utn.frba.ddsi.logistica.entities.rutas.Ruta;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ParadaMapper.class})
public interface RutaMapper {

  @Mapping(target = "id", source = "request.rutaAsignadaId")
  @Mapping(target = "distanciaTotalKm", source = "request.distanciaTotalKm")
  @Mapping(target = "duracionTotalMin", source = "request.duracionTotalMin")
  @Mapping(target = "fechaInicioEstimada", source = "request.fechaInicioEstimada")
  @Mapping(target = "fechaFinEstimada", source = "request.fechaFinEstimada")
  @Mapping(target = "camion", source = "camion")
  @Mapping(target = "paradas", source = "paradas")
  Ruta toEntity(RutaCreateRequest request, Camion camion, List<Parada> paradas);

  @Mapping(target = "camionId", source = "camion.id")
  RutaResponse toResponse(Ruta entity);
}