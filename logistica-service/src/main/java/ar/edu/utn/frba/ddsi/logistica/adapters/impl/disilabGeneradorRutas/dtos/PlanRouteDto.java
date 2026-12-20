package ar.edu.utn.frba.ddsi.logistica.adapters.impl.disilabGeneradorRutas.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record PlanRouteDto(
    String requestId,
    TimeWindowDto timeWindow,
    WarehouseDto warehouse,
    List<DeliveryDto> deliveries,
    List<TruckDto> trucks
) {

  public record TimeWindowDto(
      String start,
      String end
  ) {}

  public record WarehouseDto(
      double latitude,
      double longitude,
      String address
  ) {}

  public record DeliveryDto(
      String deliveryCode,
      double latitude,
      double longitude,
      String address,
      @JsonProperty("WeightKg") double weightKg,
      @JsonProperty("VolumeM3") double volumeM3
  ) {}

  public record TruckDto(
      String truckId,
      double weightCapacityKg,
      double volumeCapacityM3
  ) {}
}