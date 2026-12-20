package ar.edu.utn.frba.ddsi.logistica.services.impl;

import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionCreateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionResponse;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionTrackingInput;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.CamionUpdateRequest;
import ar.edu.utn.frba.ddsi.logistica.dtos.camiones.EstadoFlotaResponse;
import ar.edu.utn.frba.ddsi.logistica.exceptions.DataConflictException;
import ar.edu.utn.frba.ddsi.logistica.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.logistica.mappers.CamionMapper;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.repositories.CamionesRepository;
import ar.edu.utn.frba.ddsi.logistica.services.CamionesService;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CamionesServiceImpl implements CamionesService {
  private final CamionesRepository camionesRepository;
  private final CamionMapper camionMapper;

  public CamionesServiceImpl(
      CamionesRepository camionesRepository,
      CamionMapper camionMapper
  ) {
    this.camionesRepository = camionesRepository;
    this.camionMapper = camionMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public CamionResponse crearCamion(CamionCreateRequest req) {
    camionesRepository.findByPatente(req.patente().trim().toUpperCase())
        .ifPresent(c -> { throw new DataConflictException("La patente ya existe."); });
    Camion camion = camionMapper.toEntity(req);
    Camion camionGuardado = camionesRepository.save(camion);
    return camionMapper.toResponse(camionGuardado);
  }

  @Override
  @Transactional(readOnly = true)
  public CamionResponse obtenerCamion(String camionId) {
    return camionesRepository.findById(camionId)
        .map(camionMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró camión con ID: " + camionId));
  }

  @Override
  @Transactional(readOnly = true)
  public List<CamionResponse> obtenerCamiones() {
    return camionesRepository.findAll().stream()
        .map(camionMapper::toResponse)
        .toList();
  }

  @Override
  @Transactional(readOnly = true)
  public Page<CamionResponse> obtenerCamiones(Pageable pageable) {
    return camionesRepository.findAll(pageable)
        .map(camionMapper::toResponse);
  }

  @Override
  @Transactional(readOnly = true)
  public EstadoFlotaResponse obtenerEstadoFlota() {
    long total = camionesRepository.countTotal();
    long disponibles = camionesRepository.countByDisponible(true);
    long noDisponibles = total - disponibles;
    return new EstadoFlotaResponse(total, disponibles, noDisponibles);
  }

  @Override
  @Transactional
  public CamionResponse actualizarCamion(String camionId, CamionUpdateRequest req) {
    Camion camion = camionesRepository.findById(camionId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró camión activo con ID: " + camionId));
    if (!camion.getPatente().equalsIgnoreCase(req.patente().trim().toUpperCase())) {
      camionesRepository.findByPatente(req.patente())
          .ifPresent(c -> { throw new DataConflictException("La patente ya existe."); });
    }
    camion.actualizar(req.patente(), req.capacidadCargaKg(), req.capacidadVolumenM3(), req.alturaM());
    Camion camionGuardado = camionesRepository.save(camion);
    return camionMapper.toResponse(camionGuardado);
  }

  @Override
  @Transactional
  public void actualizarUbicacionCamion(String camionId, CamionTrackingInput req) {
    Camion camion = camionesRepository.findById(camionId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró camión con ID: " + camionId));
    camion.actualizarUbicacion(req.latitud(), req.longitud(), req.timestamp());
    camionesRepository.save(camion);
  }

  @Override
  public void eliminarCamionPorId(String camionId) {
    Camion camion = camionesRepository.findById(camionId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró camión con ID: " + camionId));
    camion.eliminar();
    camionesRepository.save(camion);
  }
}