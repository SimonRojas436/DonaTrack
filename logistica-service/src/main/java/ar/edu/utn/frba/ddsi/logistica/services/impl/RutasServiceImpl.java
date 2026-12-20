package ar.edu.utn.frba.ddsi.logistica.services.impl;

import ar.edu.utn.frba.ddsi.logistica.dtos.rutas.RutaResponse;
import ar.edu.utn.frba.ddsi.logistica.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.logistica.mappers.RutaMapper;
import ar.edu.utn.frba.ddsi.logistica.repositories.RutasRepository;
import ar.edu.utn.frba.ddsi.logistica.services.RutasService;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class RutasServiceImpl implements RutasService {
  private final RutasRepository rutasRepository;
  private final RutaMapper rutaMapper;

  public RutasServiceImpl(
      RutasRepository rutasRepository,
      RutaMapper rutaMapper
  ) {
    this.rutasRepository = rutasRepository;
    this.rutaMapper = rutaMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional(readOnly = true)
  public RutaResponse obtenerRutaPorId(String rutaId) {
    log.info("[RUTA] [CONSULTA] Buscando - ID: <{}>", rutaId);
    RutaResponse rutaResponse = rutasRepository.findById(rutaId)
        .map(rutaMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró ruta con ID: " + rutaId));
    log.info("[RUTA] [CONSULTA] Encontrada - ID: <{}>", rutaId);
    return rutaResponse;
  }

  @Override
  @Transactional(readOnly = true)
  public List<RutaResponse> obtenerRutas() {
    log.info("[RUTA] [CONSULTA] Buscando todas las rutas");
    List<RutaResponse> rutaResponses = rutasRepository.findAll().stream()
        .map(rutaMapper::toResponse)
        .toList();
    log.info("[RUTA] [CONSULTA] Completada - Cantidad: <{}>", rutaResponses.size());
    return rutaResponses;
  }
}
