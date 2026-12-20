package ar.edu.utn.frba.ddsi.incentivos.services.impl;

import ar.edu.utn.frba.ddsi.incentivos.dtos.insignias.InsigniaCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.insignias.InsigniaResponse;
import ar.edu.utn.frba.ddsi.incentivos.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.incentivos.mappers.InsigniaMapper;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Insignia;
import ar.edu.utn.frba.ddsi.incentivos.repositories.InsigniasRepository;
import ar.edu.utn.frba.ddsi.incentivos.services.InsigniasService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class InsigniasServiceImpl implements InsigniasService {
  private final InsigniasRepository insigniasRepository;
  private final InsigniaMapper insigniaMapper;

  public InsigniasServiceImpl(
      InsigniasRepository insigniasRepository,
      InsigniaMapper insigniaMapper
  ) {
    this.insigniasRepository = insigniasRepository;
    this.insigniaMapper = insigniaMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public InsigniaResponse crearInsignia(InsigniaCreateRequest req) {
    Insignia insignia = insigniaMapper.toEntity(req);
    insigniasRepository.save(insignia);
    return insigniaMapper.toResponse(insignia);
  }

  @Override
  public InsigniaResponse obtenerInsigniaPorId(String id) {
    return insigniasRepository.findById(id)
        .map(insigniaMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró insignia con ID: " + id));
  }

  @Override
  public List<InsigniaResponse> obtenerInsignias() {
    return insigniasRepository.findAll().stream()
        .map(insigniaMapper::toResponse)
        .toList();
  }
}
