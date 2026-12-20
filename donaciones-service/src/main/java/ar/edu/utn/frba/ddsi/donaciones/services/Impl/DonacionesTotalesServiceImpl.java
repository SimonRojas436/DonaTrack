package ar.edu.utn.frba.ddsi.donaciones.services.Impl;

import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesTotales.DonacionTotalCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.dtos.donacionesTotales.DonacionTotalResponse;
import ar.edu.utn.frba.ddsi.donaciones.events.publishers.DonacionSegmentadaEventPublisher;
import ar.edu.utn.frba.ddsi.donaciones.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.donaciones.mappers.BienMapper;
import ar.edu.utn.frba.ddsi.donaciones.mappers.DonacionTotalMapper;
import ar.edu.utn.frba.ddsi.donaciones.entities.bienes.Bien;
import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionTotal;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.SegmentadorDonacion;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonacionesSegmentadasRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonacionesTotalesRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonantesRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.SubcategoriasRepository;
import ar.edu.utn.frba.ddsi.donaciones.services.DonacionesTotalesService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DonacionesTotalesServiceImpl implements DonacionesTotalesService {
  private final DonacionesTotalesRepository donacionesRepository;
  private final SegmentadorDonacion segmentadorDonacion;
  private final DonantesRepository donantesRepository;
  private final SubcategoriasRepository subcategoriasRepository;
  private final DonacionesSegmentadasRepository donacionesSegmentadasRepository;
  private final DonacionTotalMapper donacionTotalMapper;
  private final BienMapper bienMapper;
  private final DonacionSegmentadaEventPublisher donacionSegmentadaEventPublisher;

  public DonacionesTotalesServiceImpl(
      DonacionesTotalesRepository donacionesRepository,
      SegmentadorDonacion segmentadorDonacion,
      DonantesRepository donantesRepository,
      SubcategoriasRepository subcategoriasRepository,
      DonacionesSegmentadasRepository donacionesSegmentadasRepository,
      DonacionTotalMapper donacionTotalMapper,
      BienMapper bienMapper,
      DonacionSegmentadaEventPublisher donacionSegmentadaEventPublisher
  ) {
    this.donacionesRepository = donacionesRepository;
    this.segmentadorDonacion = segmentadorDonacion;
    this.donantesRepository = donantesRepository;
    this.subcategoriasRepository = subcategoriasRepository;
    this.donacionesSegmentadasRepository = donacionesSegmentadasRepository;
    this.donacionTotalMapper = donacionTotalMapper;
    this.bienMapper = bienMapper;
    this.donacionSegmentadaEventPublisher = donacionSegmentadaEventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public DonacionTotalResponse crearDonacion(DonacionTotalCreateRequest req) {
    Donante donante = donantesRepository.findById(req.donanteId())
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donante con ID: " + req.donanteId()));
    List<Bien> bienes = req.bienes().stream()
        .map(b -> {
          Subcategoria subcategoria = subcategoriasRepository.findById(b.subcategoriaId())
              .orElseThrow(() -> new ResourceNotFoundException("No existe subcategoría con ID: " + b.subcategoriaId()));
          return bienMapper.toEntity(b, subcategoria);
        }).toList();
    DonacionTotal donacionTotal = donacionTotalMapper.toEntity(req, donante);
    List<DonacionSegmentada> donacionesSegmentadas = segmentadorDonacion.segmentar(donacionTotal, bienes);
    donacionTotal.setDonacionesSegmentadas(donacionesSegmentadas);
    DonacionTotal donacionTotalGuardada = donacionesRepository.save(donacionTotal);
    donacionesSegmentadasRepository.saveAll(donacionesSegmentadas);
    donacionesSegmentadas.forEach(donacionSegmentadaEventPublisher::publicarDonacionCreada);
    return donacionTotalMapper.toResponse(donacionTotalGuardada);
  }

  @Override
  @Transactional(readOnly = true)
  public DonacionTotalResponse obtenerDonacionPorId(String id) {
    return donacionesRepository.findById(id)
        .map(donacionTotalMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donación con ID: " + id));
  }

  @Override
  @Transactional(readOnly = true)
  public List<DonacionTotalResponse> obtenerDonaciones() {
    return donacionesRepository.findAll().stream()
        .map(donacionTotalMapper::toResponse)
        .collect(Collectors.toList());
  }
}
