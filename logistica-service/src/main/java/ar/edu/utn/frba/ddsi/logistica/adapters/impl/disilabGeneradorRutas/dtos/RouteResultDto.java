package ar.edu.utn.frba.ddsi.logistica.adapters.impl.disilabGeneradorRutas.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record RouteResultDto(
    @JsonProperty("event_type") String eventType,
    @JsonProperty("request_id") String requestId,
    String timestamp,
    DataDto data,
    ErrorDto error
) {

  public record DataDto(
      List<RouteDto> routes,
      List<UnassignedDeliveryDto> unassignedDeliveries
  ) {}

  public record RouteDto(
      String truckId,
      String assignedRouteId,
      String estimatedStartTime,
      String estimatedEndTime,
      double totalDistanceKm,
      int totalDurationMins,
      List<StopDto> stops
  ) {}

  public record StopDto(
      int stopNumber,
      String deliveryCode,
      String estimatedArrivalTime
  ) {}

  public record UnassignedDeliveryDto(
      String deliveryCode,
      String reason
  ) {}

  public record ErrorDto(
      String code,
      String message
  ) {}
}