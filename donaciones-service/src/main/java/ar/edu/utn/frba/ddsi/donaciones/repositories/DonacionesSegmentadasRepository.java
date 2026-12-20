package ar.edu.utn.frba.ddsi.donaciones.repositories;

import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

public interface DonacionesSegmentadasRepository {

  DonacionSegmentada save(DonacionSegmentada donacionSegmentada);

  void saveAll(List<DonacionSegmentada> donacionesSegmentadas);

  Optional<DonacionSegmentada> findById(String id);

  List<DonacionSegmentada> findAll();

  List<DonacionSegmentada> findByEstado(EstadoDonacion estado);

  Page<DonacionSegmentada> findByEstado(EstadoDonacion estado, Pageable pageable);

  List<DonacionSegmentada> findTop3EntregadasRecientes();

  Page<DonacionSegmentada> findDonacionesSegmentadasEnDepositoVencidas(LocalDate fechaActual, Pageable pageable);

  Page<DonacionSegmentada> findByDonanteYFiltros(String donanteId, EstadoDonacion estadoDonacion, String categoriaId, String subcategoriaId, Pageable pageable);

  Page<DonacionSegmentada> findAsignadasByBeneficiarioYFiltros(String beneficiarioId, EstadoDonacion estadoDonacion, String categoriaId, String subcategoriaId, Pageable pageable);

  List<DonacionSegmentada> findVinculadasABeneficiarioYFiltrosBase(String beneficiarioId, String categoriaId, String subcategoriaId);

  List<DonacionSegmentada> findAll(Specification<DonacionSegmentada> specification);
}