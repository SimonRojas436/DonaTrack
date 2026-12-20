package ar.edu.utn.frba.ddsi.incentivos.services.impl;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;
import ar.edu.utn.frba.ddsi.incentivos.events.publishers.CategoriaEventPublisher;
import ar.edu.utn.frba.ddsi.incentivos.events.publishers.MisionEventPublisher;
import ar.edu.utn.frba.ddsi.incentivos.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.incentivos.mappers.DonacionMapper;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.Donacion;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.CategoriaDonante;
import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.EvaluadorLudificacion;
import ar.edu.utn.frba.ddsi.incentivos.repositories.DonacionesRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.DonantesRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.ProgresosRepository;
import ar.edu.utn.frba.ddsi.incentivos.services.LudificacionService;
import java.util.List;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class LudificacionServiceImpl implements LudificacionService {
  private final DonantesRepository donantesRepository;
  private final ProgresosRepository progresosRepository;
  private final DonacionesRepository donacionesRepository;
  private final EvaluadorLudificacion evaluadorLudificacion;
  private final MisionEventPublisher misionEventPublisher;
  private final CategoriaEventPublisher categoriaEventPublisher;
  private final DonacionMapper donacionMapper;

  public LudificacionServiceImpl(
      DonantesRepository donantesRepository,
      ProgresosRepository progresosRepository,
      DonacionesRepository donacionesRepository,
      EvaluadorLudificacion evaluadorLudificacion,
      MisionEventPublisher misionEventPublisher,
      CategoriaEventPublisher categoriaEventPublisher,
      DonacionMapper donacionMapper
  ) {
    this.donantesRepository = donantesRepository;
    this.progresosRepository = progresosRepository;
    this.donacionesRepository = donacionesRepository;
    this.evaluadorLudificacion = evaluadorLudificacion;
    this.misionEventPublisher = misionEventPublisher;
    this.categoriaEventPublisher = categoriaEventPublisher;
    this.donacionMapper = donacionMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public void procesarEventoDonacion(EventoDonacion eventoDonacion) {
    Donante donante = donantesRepository.findById(eventoDonacion.donanteId())
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donante con ID: " + eventoDonacion.donanteId()));

    Optional<Donacion> donacionPrevia = donacionesRepository.findById(eventoDonacion.donacionId());
    if (donacionPrevia.filter(d -> d.isExitosa() || !eventoDonacion.exitosa()).isPresent()) {
      log.info("🛑 [IDEMPOTENCIA] Evento omitido para la donación ID: {}", eventoDonacion.donacionId());
      return;
    }

    Donacion donacion = donacionPrevia.orElseGet(() -> donacionMapper.toEntity(eventoDonacion, donante));
    if (eventoDonacion.exitosa()) donacion.marcarExitosa(eventoDonacion.beneficiarioId(), eventoDonacion.fechaHoraEventoDonacion());
    donacionesRepository.save(donacion);

    CategoriaDonante categoriaPrevia = donante.getCategoriaDonante();
    List<Progreso> progresosAfectados = evaluadorLudificacion.procesarImpacto(donante, eventoDonacion);

    System.out.println("🔍 [LUDIFICACION] Progresos afectados: " + progresosAfectados.size());
    for (Progreso p : progresosAfectados) {
      System.out.println("🔍 [LUDIFICACION] Progreso ID: " + p.getId() + ", Categorías únicas: " + p.getCantidadCategoriasUnicas());
      System.out.println("🔍 [LUDIFICACION] HashSet de categorías: " + p.getCategoriasRegistradas());
    }

    if (progresosAfectados.isEmpty()) return;

    System.out.println("🔍 [LUDIFICACION] Guardando progresos...");
    progresosRepository.saveAll(progresosAfectados);
    System.out.println("🔍 [LUDIFICACION] Progresos guardados exitosamente");
    
    donantesRepository.save(donante);

    progresosAfectados.stream()
        .filter(Progreso::isCompletado)
        .forEach(misionEventPublisher::publicarMisionCumplida);

    if (!donante.getCategoriaDonante().equals(categoriaPrevia)) {
      log.info("⭐ Subida de categoría: {} ➔ {}", categoriaPrevia.getDescripcion(), donante.getCategoriaDonante().getDescripcion());
      categoriaEventPublisher.publicarCategoriaCambio(donante);
    }
  }
}
