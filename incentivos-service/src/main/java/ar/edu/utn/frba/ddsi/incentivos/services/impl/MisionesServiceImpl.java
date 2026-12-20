package ar.edu.utn.frba.ddsi.incentivos.services.impl;

import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionResponse;
import ar.edu.utn.frba.ddsi.incentivos.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.incentivos.mappers.MisionMapper;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Insignia;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import ar.edu.utn.frba.ddsi.incentivos.repositories.InsigniasRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.MisionesRepository;
import ar.edu.utn.frba.ddsi.incentivos.services.MisionesService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MisionesServiceImpl implements MisionesService {
  private final MisionesRepository misionesRepository;
  private final InsigniasRepository insigniasRepository;
  private final MisionMapper misionMapper;

  public MisionesServiceImpl(
      MisionesRepository misionesRepository,
      MisionMapper misionMapper,
      InsigniasRepository insigniasRepository
  ) {
    this.misionesRepository = misionesRepository;
    this.insigniasRepository = insigniasRepository;
    this.misionMapper = misionMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public MisionResponse crearMision(MisionCreateRequest req) {
    Insignia insignia = insigniasRepository.findById(req.insigniaId())
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró insignia con ID: " + req.insigniaId()));
    Mision siguienteMision = (req.siguienteMisionId() != null) ?
        misionesRepository.findById(req.siguienteMisionId())
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró misión con ID: " + req.siguienteMisionId()))
        : null;
    Mision mision = misionMapper.toEntity(req, insignia, siguienteMision);
    misionesRepository.save(mision);
    return misionMapper.toResponse(mision);
  }

  @Override
  public MisionResponse obtenerMisionPorId(String id) {
    return misionesRepository.findById(id)
        .map(misionMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró mision con ID: " + id));
  }

  @Override
  public List<MisionResponse> obtenerMisiones() {
    return misionesRepository.findAll().stream()
        .map(misionMapper::toResponse)
        .toList();
  }
}
