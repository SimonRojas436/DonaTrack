package ar.edu.utn.frba.ddsi.logistica.adapters;

import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.entities.entregas.Entrega;
import java.util.List;

public interface GeneradorRutasAdapter {

  void solicitarPlanificacion(String requestId, List<Entrega> entregas, List<Camion> camiones);
}
