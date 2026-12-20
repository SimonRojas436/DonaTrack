package ar.edu.utn.frba.ddsi.logistica.services;

import ar.edu.utn.frba.ddsi.logistica.dtos.planificaciones.PlanificacionResultRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.planificaciones.PlanificacionResponse;
import java.util.List;

public interface PlanificacionService {

  void crearPlanificacion();

  PlanificacionResponse obtenerPlanificacionPorId(String id);

  List<PlanificacionResponse> obtenerPlanificaciones();

  void procesarPlanificacion(PlanificacionResultRequest dto);
}
