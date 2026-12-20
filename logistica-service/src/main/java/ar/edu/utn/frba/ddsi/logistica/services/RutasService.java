package ar.edu.utn.frba.ddsi.logistica.services;

import ar.edu.utn.frba.ddsi.logistica.dtos.rutas.RutaResponse;
import java.util.List;

public interface RutasService {

  RutaResponse obtenerRutaPorId(String id);

  List<RutaResponse> obtenerRutas();
}
