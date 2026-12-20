package ar.edu.utn.frba.ddsi.incentivos.services.impl;

import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.CategoriaDonanteResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.DonanteCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.DonanteResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.insignias.InsigniaResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.metricas.MetricasAcumuladasResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.metricas.MetricasMensualesResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.MisionResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.misiones.SecuenciaMisionesResponse;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.DonanteCreadoEvent;
import ar.edu.utn.frba.ddsi.incentivos.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.incentivos.mappers.DonanteMapper;
import ar.edu.utn.frba.ddsi.incentivos.mappers.InsigniaMapper;
import ar.edu.utn.frba.ddsi.incentivos.mappers.MetricasMapper;
import ar.edu.utn.frba.ddsi.incentivos.mappers.MisionMapper;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.CategoriaDonante;
import ar.edu.utn.frba.ddsi.incentivos.entities.metricas.Metricas;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Insignia;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import ar.edu.utn.frba.ddsi.incentivos.repositories.CategoriasRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.DonantesRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.MetricasRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.ProgresosRepository;
import ar.edu.utn.frba.ddsi.incentivos.services.DonantesService;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DonantesServiceImpl implements DonantesService {
  private final DonantesRepository donantesRepository;
  private final CategoriasRepository categoriasRepository;
  private final MetricasRepository metricasRepository;
  private final DonanteMapper donanteMapper;
  private final MetricasMapper metricasMapper;
  private final MisionMapper misionMapper;
  private final InsigniaMapper insigniaMapper;
  private final ProgresosRepository progresosRepository;

  public DonantesServiceImpl(
      DonantesRepository donantesRepository,
      CategoriasRepository categoriasRepository,
      MetricasRepository metricasRepository,
      MetricasMapper metricasMapper,
      DonanteMapper donanteMapper,
      MisionMapper misionMapper,
      InsigniaMapper insigniaMapper,
      ProgresosRepository progresosRepository
  ) {
    this.donantesRepository = donantesRepository;
    this.categoriasRepository = categoriasRepository;
    this.metricasRepository = metricasRepository;
    this.metricasMapper = metricasMapper;
    this.donanteMapper = donanteMapper;
    this.misionMapper = misionMapper;
    this.insigniaMapper = insigniaMapper;
    this.progresosRepository = progresosRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public DonanteResponse crearDonante(DonanteCreateRequest req) {
    CategoriaDonante categoriaInicial = categoriasRepository.findInicial()
        .orElseThrow(() -> new ResourceNotFoundException("Error de configuración"));
    Donante donante = donanteMapper.toEntity(req, categoriaInicial);
    if (categoriaInicial.obtenerPrimeraMision() != null) {
      donante.setProgresoActual(new Progreso(donante, categoriaInicial.obtenerPrimeraMision()));
    }
    Donante donanteGuardado = donantesRepository.save(donante);
    return donanteMapper.toResponse(donanteGuardado);
  }

  @Override
  @Transactional
  public void crearDonante(DonanteCreadoEvent event) {
    CategoriaDonante categoriaInicial = categoriasRepository.findInicial()
        .orElseThrow(() -> new ResourceNotFoundException("Error de configuración"));
    Donante donante = donanteMapper.toEntity(event, categoriaInicial);
    if (categoriaInicial.obtenerPrimeraMision() != null) {
      donante.setProgresoActual(new Progreso(donante, categoriaInicial.obtenerPrimeraMision()));
    }
    donantesRepository.save(donante);
  }

  @Override
  public MetricasMensualesResponse obtenerMetricasActualesPorUsuarioId(String usuarioId) {
    System.out.println("=== DEBUG DonantesServiceImpl.obtenerMetricasActualesPorUsuarioId ===");
    System.out.println("usuarioId: " + usuarioId);

    Donante donante = donantesRepository.findByUsuarioId(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró un perfil de donante asociado al usuario:" + usuarioId));

    System.out.println("donante encontrado: " + donante.getId());

    YearMonth periodoActual = YearMonth.now();
    System.out.println("periodoActual: " + periodoActual);

    Metricas metricasActuales = metricasRepository.findByDonanteIdAndPeriodo(donante.getId(), periodoActual)
        .orElseGet(() -> {
          System.out.println("No se encontraron metricas, creando nuevas");
          return new Metricas(donante, periodoActual);
        });

    System.out.println("metricasActuales.getCantidadDonaciones(): " + metricasActuales.getCantidadDonaciones());
    System.out.println("metricasActuales.getBeneficiariosAyudados(): " + metricasActuales.getBeneficiariosAyudados());
    System.out.println("metricasActuales.obetenerCantidadBeneficiariosAyudados(): " + metricasActuales.obetenerCantidadBeneficiariosAyudados());

    MetricasMensualesResponse response = metricasMapper.toMensualesResponse(
        donante, periodoActual,
        metricasActuales.getCantidadDonaciones(), metricasActuales.obetenerCantidadBeneficiariosAyudados()
    );

    System.out.println("Response - cantidadDonaciones: " + response.cantidadDonaciones());
    System.out.println("Response - cantidadBeneficiariosAyudados: " + response.cantidadBeneficiariosAyudados());
    System.out.println("=== FIN DEBUG DonantesServiceImpl ===");

    return response;
  }

  @Override
  public MetricasAcumuladasResponse obtenerMetricasAcumuladasPorUsuarioId(String usuarioId) {
    Donante donante = donantesRepository.findByUsuarioId(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró un perfil de donante asociado al usuario:" + usuarioId));
    List<Metricas> metricasAcumuladas = metricasRepository.findByDonanteId(donante.getId());
    int cantidadDonaciones = metricasAcumuladas.stream().mapToInt(Metricas::getCantidadDonaciones).sum();
    Set<String> beneficiariosUnicosHistoricos = metricasAcumuladas.stream()
        .flatMap(m -> m.getBeneficiariosAyudados().stream()).collect(Collectors.toSet());
    return metricasMapper.toAcumuladasResponse(donante, cantidadDonaciones, beneficiariosUnicosHistoricos.size());
  }

  @Override
  public List<MisionResponse> obtenerMisionesCompletadasPorUsuarioId(String usuarioId) {
    Donante donante = donantesRepository.findById(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró un perfil de donante asociado al usuario:" + usuarioId));
    List<Mision> misiones = progresosRepository.findAllByDonanteIdAndCompletadoTrue(donante.getId()).stream()
        .map(Progreso::getMision)
        .toList();
    return misionMapper.toResponseList(misiones);
  }

  @Override
  public SecuenciaMisionesResponse obtenerSecuenciaMisionesPorUsuarioId(String usuarioId) {
    Donante donante = donantesRepository.findByUsuarioId(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró un perfil de donante asociado al usuario:" + usuarioId));
    Progreso progresoActual = donante.getProgresoActual();
    Mision misionAnterior = null;
    Mision misionActual = (progresoActual != null) ? progresoActual.getMision() : null;
    Mision misionSiguiente = (misionActual != null) ? misionActual.obtenerSiguienteMision() : null;
    if (progresoActual != null && !progresoActual.isCompletado()) {
      misionAnterior = progresosRepository
          .findFirstByDonanteIdAndCompletadoTrueOrderByFechaHoraCompletadoDesc(donante.getId())
          .map(Progreso::getMision)
          .orElse(null);
    }
    return misionMapper.toSecuenciaResponse(misionAnterior, progresoActual, misionSiguiente);
  }

  @Override
  public List<InsigniaResponse> obtenerInsigniasObtenidasPorUsuarioId(String usuarioId) {
    Donante donante = donantesRepository.findByUsuarioId(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró un perfil de donante asociado al usuario:" + usuarioId));
    List<Insignia> insignias = progresosRepository.findAllByDonanteIdAndCompletadoTrue(donante.getId()).stream()
        .map(p -> p.getMision().getInsignia())
        .collect(Collectors.toMap(Insignia::getId, insignia -> insignia, (v, nuevo) -> v))
        .values().stream()
        .toList();
    return insigniaMapper.toResponseList(insignias);
  }

  @Override
  public CategoriaDonanteResponse obtenerCategoriaDonantePorUsuarioId(String usuarioId) {
    Donante donante = donantesRepository.findByUsuarioId(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró un perfil de donante asociado al usuario:" + usuarioId));
    List<Metricas> metricasAcumuladas = metricasRepository.findByDonanteId(donante.getId());
    return donanteMapper.toCategoriaDonanteResponse(donante, metricasAcumuladas);
  }

  @Override
  public List<MetricasMensualesResponse> obtenerHistorialMetricasPorUsuarioId(String usuarioId) {
    Donante donante = donantesRepository.findByUsuarioId(usuarioId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró un perfil de donante asociado al usuario:" + usuarioId));
    List<Metricas> metricasMensuales = metricasRepository.findByDonanteId(donante.getId());
    return metricasMensuales.stream()
        .map(m -> metricasMapper.toMensualesResponse(
            donante,
            m.getPeriodo(),
            m.getCantidadDonaciones(),
            m.obetenerCantidadBeneficiariosAyudados()
        ))
        .sorted(Comparator.comparing(MetricasMensualesResponse::periodo))
        .toList();
  }
}