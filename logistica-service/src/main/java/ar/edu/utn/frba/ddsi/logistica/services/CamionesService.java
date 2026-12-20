package ar.edu.utn.frba.ddsi.logistica.services;

import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionResponse;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionTrackingInput;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionUpdateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.EstadoFlotaResponse;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CamionesService {

  CamionResponse crearCamion(CamionCreateRequest req);

  CamionResponse obtenerCamion(String camionId);

  List<CamionResponse> obtenerCamiones();

  Page<CamionResponse> obtenerCamiones(Pageable pageable);

  EstadoFlotaResponse obtenerEstadoFlota();

  CamionResponse actualizarCamion(String camionId, CamionUpdateRequest req);

  void actualizarUbicacionCamion(String camionId, CamionTrackingInput req);

  void eliminarCamionPorId(String camionId);
}
