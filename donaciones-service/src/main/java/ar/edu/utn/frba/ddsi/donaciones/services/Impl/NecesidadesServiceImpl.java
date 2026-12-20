package ar.edu.utn.frba.ddsi.donaciones.services.Impl;

import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadUpdateRequest;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.TipoNecesidad;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.donaciones.mappers.NecesidadMapper;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.EntidadBeneficiaria;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import ar.edu.utn.frba.ddsi.donaciones.repositories.BeneficiariosRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.NecesidadesRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.SubcategoriasRepository;
import ar.edu.utn.frba.ddsi.donaciones.services.NecesidadesService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NecesidadesServiceImpl implements NecesidadesService {
  private final NecesidadesRepository necesidadesRepository;
  private final SubcategoriasRepository subcategoriasRepository;
  private final BeneficiariosRepository beneficiariosRepository;
  private final NecesidadMapper necesidadMapper;

  public NecesidadesServiceImpl(
      NecesidadesRepository necesidadesRepository,
      SubcategoriasRepository subcategoriasRepository,
      BeneficiariosRepository beneficiariosRepository,
      NecesidadMapper necesidadMapper
  ) {
    this.necesidadesRepository = necesidadesRepository;
    this.subcategoriasRepository = subcategoriasRepository;
    this.beneficiariosRepository = beneficiariosRepository;
    this.necesidadMapper = necesidadMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public NecesidadResponse crearNecesidad(NecesidadCreateRequest req) {
    Subcategoria subcategoria = subcategoriasRepository.findById(req.subcategoriaId())
        .orElseThrow(() -> new ResourceNotFoundException("Subcategoría no encontrada"));
    EntidadBeneficiaria beneficiario = beneficiariosRepository.findByUsuarioId(req.usuarioId())
        .orElseThrow(() -> new ResourceNotFoundException("Beneficiario no encontrado"));
    Necesidad necesidad = necesidadMapper.toEntity(req, subcategoria, beneficiario);
    Necesidad necesidadGuardada = necesidadesRepository.save(necesidad);
    return necesidadMapper.toResponse(necesidadGuardada);
  }

  @Override
  @Transactional(readOnly = true)
  public NecesidadResponse obtenerNecesidadPorId(String id) {
    return necesidadesRepository.findById(id)
        .map(necesidadMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró necesidad con ID: " + id));
  }

  @Override
  @Transactional(readOnly = true)
  public List<NecesidadResponse> obtenerNecesidades() {
    return necesidadesRepository.findAll().stream()
        .map(necesidadMapper::toResponse)
        .collect(Collectors.toList());
  }

  @Transactional
  public NecesidadResponse actualizarNecesidadPorId(String id, NecesidadUpdateRequest  req) {
    Necesidad necesidad = necesidadesRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró necesidad con ID: " + id));
    Subcategoria subcategoria = subcategoriasRepository.findById(req.subcategoriaId())
        .orElseThrow(() -> new ResourceNotFoundException("Subcategoría no encontrada"));
    necesidad.setDescripcion(req.descripcion());
    necesidad.setSubcategoria(subcategoria);
    necesidad.setCantidadRequerida(req.cantidadRequerida());
    necesidad.setPeriodo(req.periodo());
    necesidadesRepository.save(necesidad);
    return necesidadMapper.toResponse(necesidad);
  }

  @Override
  @Transactional
  public void eliminarNecesidadPorId(String id) {
    Necesidad necesidad = necesidadesRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró necesidad activa con ID: " + id));
    necesidad.eliminar();
    necesidadesRepository.save(necesidad);
  }

  @Override
  @Transactional
  public void renovarNecesidadesRecurrentes(LocalDate fechaReferencia) {
    List<Necesidad> necesidadesRecurrentes = necesidadesRepository.findByTipoNecesidadAndFueDuplicadoFalseAndEliminadaFalse(TipoNecesidad.RECURRENTE);
    List<Necesidad> nuevasNecesidadesRecurrentes = new ArrayList<>();
    List<Necesidad> necesidadesAMarcar = new ArrayList<>();
    for (Necesidad necesidad : necesidadesRecurrentes) {
      if (necesidad.esRenovable(fechaReferencia)) {
        necesidad.marcarComoSatisfecha();
        Necesidad nuevaNecesidadRecurrente = necesidad.renovar(fechaReferencia);
        nuevasNecesidadesRecurrentes.add(nuevaNecesidadRecurrente);
        necesidad.setFueDuplicado(true);
        necesidadesAMarcar.add(necesidad);
      }
    }
    if (!nuevasNecesidadesRecurrentes.isEmpty()) { necesidadesRepository.saveAll(nuevasNecesidadesRecurrentes); }
    if (!necesidadesAMarcar.isEmpty()) { necesidadesRepository.saveAll(necesidadesAMarcar); }
  }
}
