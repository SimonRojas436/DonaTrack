package ar.edu.utn.frba.ddsi.donaciones.services.Impl;

import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioProfileResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.beneficiarios.BeneficiarioUpdateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.DonacionSegmentadaResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesSegementadas.cambioEstado.CambioEstadoDonacionResponse;
import ar.edu.utn.frba.ddsi.donaciones.dtos.necesidades.NecesidadResponse;
import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.EntidadBeneficiaria;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.HistorialAsignacionDonacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import ar.edu.utn.frba.ddsi.donaciones.events.publishers.BeneficiarioEventPublisher;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.DataConflictException;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.donaciones.mappers.BeneficiarioMapper;
import ar.edu.utn.frba.ddsi.donaciones.mappers.DonacionSegmentadaMapper;
import ar.edu.utn.frba.ddsi.donaciones.mappers.NecesidadMapper;
import ar.edu.utn.frba.ddsi.donaciones.repositories.BeneficiariosRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonacionesSegmentadasRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.NecesidadesRepository;
import ar.edu.utn.frba.ddsi.donaciones.services.BeneficiariosService;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BeneficiariosServiceImpl implements BeneficiariosService {
  private final BeneficiariosRepository beneficiariosRepository;
  private final NecesidadesRepository necesidadesRepository;
  private final DonacionesSegmentadasRepository donacionesSegmentadasRepository;
  private final BeneficiarioMapper beneficiarioMapper;
  private final DonacionSegmentadaMapper donacionSegmentadaMapper;
  private final NecesidadMapper necesidadMapper;
  private final BeneficiarioEventPublisher beneficiarioEventPublisher;

  public BeneficiariosServiceImpl(
      BeneficiariosRepository beneficiariosRepository,
      NecesidadesRepository necesidadesRepository,
      DonacionesSegmentadasRepository donacionesSegmentadasRepository,
      BeneficiarioMapper beneficiarioMapper,
      DonacionSegmentadaMapper donacionSegmentadaMapper,
      NecesidadMapper necesidadMapper,
      BeneficiarioEventPublisher beneficiarioEventPublisher
  ) {
    this.beneficiariosRepository = beneficiariosRepository;
    this.necesidadesRepository = necesidadesRepository;
    this.donacionesSegmentadasRepository = donacionesSegmentadasRepository;
    this.beneficiarioMapper = beneficiarioMapper;
    this.donacionSegmentadaMapper = donacionSegmentadaMapper;
    this.necesidadMapper = necesidadMapper;
    this.beneficiarioEventPublisher = beneficiarioEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public BeneficiarioResponse crearBeneficiario(String usuarioId, BeneficiarioCreateRequest req) {
    beneficiariosRepository.findByEmail(req.email() != null ? req.email().trim().toLowerCase() : "")
        .ifPresent(b -> { throw new DataConflictException("El correo electrónico ya se encuentra registrado."); });
    EntidadBeneficiaria beneficiario = beneficiarioMapper.toEntity(usuarioId, req);
    EntidadBeneficiaria beneficiarioGuardado = beneficiariosRepository.save(beneficiario);
    beneficiarioEventPublisher.publicarBeneficiarioCreado(beneficiarioGuardado, req.telefono(), req.correosRepresentantes());
    return beneficiarioMapper.toResponse(beneficiarioGuardado);
  }

  @Override
  @Transactional(readOnly = true)
  public BeneficiarioResponse obtenerBeneficiarioPorId(String id) {
    return beneficiariosRepository.findById(id)
        .map(beneficiarioMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró beneficiario con ID: " + id));
  }

  @Override
  @Transactional(readOnly = true)
  public BeneficiarioProfileResponse obtenerBeneficiarioPorUsuarioId(String usuarioId) {
    EntidadBeneficiaria entidadBeneficiaria = beneficiariosRepository.findByUsuarioId(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró beneficiario con usuarioId: " + usuarioId));
    return new BeneficiarioProfileResponse(
        entidadBeneficiaria.getId(),
        entidadBeneficiaria.getUsuarioId(),
        entidadBeneficiaria.getRazonSocial(),
        entidadBeneficiaria.getDireccion()
    );
  }

  @Override
  @Transactional(readOnly = true)
  public Page<BeneficiarioResponse> obtenerBeneficiarios(Pageable pageable) {
    return beneficiariosRepository.findAll(pageable)
        .map(beneficiarioMapper::toResponse);
  }

  @Override
  @Transactional(readOnly = true)
  public Page<DonacionSegmentadaResponse> obtenerDonacionesAsignadasPorUsuarioId(
      String usuarioId,
      EstadoDonacion estado,
      String categoriaId,
      String subcategoriaId,
      Pageable pageable
  ) {
    EntidadBeneficiaria entidadBeneficiaria = beneficiariosRepository.findByUsuarioId(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró entidad beneficiaria vinculada al usuario: " + usuarioId));

    String beneficiarioId = entidadBeneficiaria.getId();

    List<DonacionSegmentada> vinculadas = donacionesSegmentadasRepository
        .findVinculadasABeneficiarioYFiltrosBase(beneficiarioId, categoriaId, subcategoriaId);

    List<DonacionSegmentadaResponse> respuestasFiltradas = new ArrayList<>();
    for (DonacionSegmentada donacion : vinculadas) {
      DonacionSegmentadaResponse response = mapearParaBeneficiario(donacion, beneficiarioId);
      if (estado == null || response.estado() == estado) {
        respuestasFiltradas.add(response);
      }
    }

    int start = (int) pageable.getOffset();
    if (start >= respuestasFiltradas.size()) {
      return new PageImpl<>(List.of(), pageable, respuestasFiltradas.size());
    }
    int end = Math.min(start + pageable.getPageSize(), respuestasFiltradas.size());
    return new PageImpl<>(respuestasFiltradas.subList(start, end), pageable, respuestasFiltradas.size());
  }

  private DonacionSegmentadaResponse mapearParaBeneficiario(DonacionSegmentada donacion, String beneficiarioId) {
    DonacionSegmentadaResponse base = donacionSegmentadaMapper.toResponse(donacion);

    if (donacion.esBeneficiarioActual(beneficiarioId)) {
      return base;
    }

    Optional<HistorialAsignacionDonacion> registroHistorico = donacion.getHistorialAsignaciones() == null
        ? Optional.empty()
        : donacion.getHistorialAsignaciones().stream()
          .filter(h -> beneficiarioId.equals(h.getBeneficiarioId()))
          .reduce((first, second) -> second);

    List<CambioEstadoDonacionResponse> cambios = new ArrayList<>(
        base.cambiosEstado() != null ? base.cambiosEstado() : List.of()
    );

    boolean yaTieneFallida = cambios.stream().anyMatch(c -> c.estado() == EstadoDonacion.ENTREGA_FALLIDA);
    if (!yaTieneFallida) {
      String motivo = registroHistorico
          .map(HistorialAsignacionDonacion::getMotivoFallo)
          .filter(m -> m != null && !m.isBlank())
          .map(m -> "Intento de entrega fallido. Motivo: " + m)
          .orElse("Intento de entrega fallido.");
      java.time.LocalDate fecha = registroHistorico
          .map(h -> h.getFechaRegistro() != null ? h.getFechaRegistro().toLocalDate() : java.time.LocalDate.now())
          .orElse(java.time.LocalDate.now());
      cambios.add(new CambioEstadoDonacionResponse(null, EstadoDonacion.ENTREGA_FALLIDA, motivo, fecha));
    }

    String necesidadId = registroHistorico
        .map(h -> h.getNecesidad() != null ? h.getNecesidad().getId() : null)
        .orElse(base.necesidadSatisfechaId());

    String razonSocial = registroHistorico
        .map(h -> h.getNecesidad() != null && h.getNecesidad().getEntidadBeneficiaria() != null
            ? h.getNecesidad().getEntidadBeneficiaria().getRazonSocial()
            : null)
        .orElse(base.entidadBeneficiaria());

    return new DonacionSegmentadaResponse(
        base.id(),
        base.donacionTotalId(),
        base.subcategoria(),
        base.categoria(),
        base.bienes(),
        EstadoDonacion.ENTREGA_FALLIDA,
        cambios,
        base.fechaHoraCreacion(),
        base.fechaAsignacion(),
        necesidadId,
        razonSocial
    );
  }

  @Override
  @Transactional(readOnly = true)
  public Page<NecesidadResponse> obtenerNecesidadesPorUsuarioId(String usuarioId, Pageable pageable) {
    EntidadBeneficiaria entidadBeneficiaria = beneficiariosRepository.findByUsuarioId(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró entidad beneficiaria vinculada al usuario: " + usuarioId));
    return necesidadesRepository
        .findByBeneficiarioId(entidadBeneficiaria.getId(), pageable)
        .map(necesidadMapper::toResponse);
  }

  @Override
  @Transactional
  public BeneficiarioResponse actualizarBeneficiarioPorId(String id, BeneficiarioUpdateRequest req) {
    EntidadBeneficiaria beneficiario = beneficiariosRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró beneficiario con ID: " + id));
    beneficiario.setRazonSocial(req.razonSocial());
    beneficiario.setDescripcion(req.descripcion());
    beneficiario.setUrlFoto(req.urlFoto());
    beneficiario.setDireccion(req.direccion());
    beneficiario.setLatitud(req.latitud());
    beneficiario.setLongitud(req.longitud());
    beneficiariosRepository.save(beneficiario);
    return beneficiarioMapper.toResponse(beneficiario);
  }

  @Override
  @Transactional
  public void eliminarBeneficiarioPorId(String id) {
    EntidadBeneficiaria beneficiario = beneficiariosRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró beneficiario con ID: " + id));
    beneficiario.eliminar();
    beneficiariosRepository.save(beneficiario);
    necesidadesRepository.softDeleteByBeneficiarioId(id);
  }
}