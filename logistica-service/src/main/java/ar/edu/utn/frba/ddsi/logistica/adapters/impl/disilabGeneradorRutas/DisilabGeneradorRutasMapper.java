package ar.edu.utn.frba.ddsi.logistica.adapters.impl.disilabGeneradorRutas;

import ar.edu.utn.frba.ddsi.logistica.adapters.impl.disilabGeneradorRutas.dtos.PlanRouteDto;
import ar.edu.utn.frba.ddsi.logistica.adapters.impl.disilabGeneradorRutas.dtos.RouteResultDto;
import ar.edu.utn.frba.ddsi.logistica.dtos.paradas.ParadaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.planificaciones.PlanificacionResultRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.rutas.RutaCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import java.time.Instant;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DisilabGeneradorRutasMapper {

  @Mapping(target = "requestId", source = "requestId")
  @Mapping(target = "esExitosa", expression = "java(\"routing.completed\".equals(response.eventType()))")
  @Mapping(target = "rutas", source = "data.routes")
  @Mapping(target = "entregasNoAsignadasIds", source = "data.unassignedDeliveries")
  PlanificacionResultRequest toResultRequest(RouteResultDto response);

  @Mapping(target = "camionId", source = "truckId")
  @Mapping(target = "rutaAsignadaId", source = "assignedRouteId")
  @Mapping(target = "fechaInicioEstimada", source = "estimatedStartTime")
  @Mapping(target = "fechaFinEstimada", source = "estimatedEndTime")
  @Mapping(target = "distanciaTotalKm", source = "totalDistanceKm")
  @Mapping(target = "duracionTotalMin", source = "totalDurationMins")
  @Mapping(target = "paradas", source = "stops")
  RutaCreateRequest toRutaCreateRequest(RouteResultDto.RouteDto routeDto);

  @Mapping(target = "numeroParada", source = "stopNumber")
  @Mapping(target = "entregaId", source = "deliveryCode")
  @Mapping(target = "llegadaEstimada", source = "estimatedArrivalTime")
  ParadaCreateRequest toParadaCreateRequest(RouteResultDto.StopDto stopDto);

  default String mapUnassigned(RouteResultDto.UnassignedDeliveryDto dto) {
    return dto == null ? null : dto.deliveryCode();
  }

  default Instant mapStringToInstant(String source) {
    return source == null ? null : Instant.parse(source);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Mapping(target = "requestId", source = "requestId")
  @Mapping(target = "timeWindow", source = "timeWindow")
  @Mapping(target = "warehouse", source = "warehouse")
  @Mapping(target = "deliveries", source = "entregas")
  @Mapping(target = "trucks", source = "camiones")
  PlanRouteDto toRequest(String requestId, PlanRouteDto.TimeWindowDto timeWindow, PlanRouteDto.WarehouseDto warehouse, List<Entrega> entregas, List<Camion> camiones);

  @Mapping(target = "deliveryCode", source = "id")
  @Mapping(target = "latitude", source = "destino.ubicacion.latitud")
  @Mapping(target = "longitude", source = "destino.ubicacion.longitud")
  @Mapping(target = "address", source = "destino.ubicacion.direccion")
  @Mapping(target = "weightKg", source = "pesoKg")
  @Mapping(target = "volumeM3", source = "volumenM3")
  PlanRouteDto.DeliveryDto toDeliveryDto(Entrega entrega);

  @Mapping(target = "truckId", source = "id")
  @Mapping(target = "weightCapacityKg", source = "capacidadCargaKg")
  @Mapping(target = "volumeCapacityM3", source = "capacidadVolumenM3")
  PlanRouteDto.TruckDto toTruckDto(Camion camion);
}
