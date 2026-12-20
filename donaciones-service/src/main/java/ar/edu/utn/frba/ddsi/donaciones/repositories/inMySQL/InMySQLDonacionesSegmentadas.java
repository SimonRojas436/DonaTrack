package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL;

import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import ar.edu.utn.frba.ddsi.donaciones.repositories.DonacionesSegmentadasRepository;
import ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA.JPADonacionesSegmentadasRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

@Repository
public class InMySQLDonacionesSegmentadas implements DonacionesSegmentadasRepository {
  private final JPADonacionesSegmentadasRepository jpaRepository;

  public InMySQLDonacionesSegmentadas(
      JPADonacionesSegmentadasRepository jpaRepository
  ) {
    this.jpaRepository = jpaRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public DonacionSegmentada save(DonacionSegmentada donacionSegmentada) {
    return jpaRepository.save(donacionSegmentada);
  }

  @Override
  public void saveAll(List<DonacionSegmentada> donacionesSegmentadas) {
    jpaRepository.saveAll(donacionesSegmentadas);
  }

  @Override
  public Optional<DonacionSegmentada> findById(String id) {
    return jpaRepository.findById(id);
  }

  @Override
  public List<DonacionSegmentada> findAll() {
    return jpaRepository.findAll();
  }

  @Override
  public List<DonacionSegmentada> findByEstado(EstadoDonacion estadoDonacion) {
    return jpaRepository.findByEstado(estadoDonacion);
  }

  @Override
  public Page<DonacionSegmentada> findByEstado(EstadoDonacion estadoDonacion, Pageable pageable) {
    return jpaRepository.findByEstado(estadoDonacion, pageable);
  }

  @Override
  public List<DonacionSegmentada> findTop3EntregadasRecientes() {
    return jpaRepository.findEntregadasRecientes(PageRequest.of(0, 3));
  }

  @Override
  public Page<DonacionSegmentada> findDonacionesSegmentadasEnDepositoVencidas(LocalDate fechaActual, Pageable pageable) {
    return jpaRepository.findDonacionesSegmentadasEnDepositoVencidas(fechaActual, pageable);
  }

  @Override
  public Page<DonacionSegmentada> findByDonanteYFiltros(
      String donanteId,
      EstadoDonacion estado,
      String categoriaId,
      String subcategoriaId,
      Pageable pageable
  ) {
    return jpaRepository.findByDonanteYFiltros(donanteId, estado, categoriaId, subcategoriaId, pageable);
  }

  @Override
  public Page<DonacionSegmentada> findAsignadasByBeneficiarioYFiltros(
      String beneficiarioId,
      EstadoDonacion estado,
      String categoriaId,
      String subcategoriaId,
      Pageable pageable
  ) {
    return jpaRepository.findByBeneficiarioIdAndFiltros(beneficiarioId, estado, categoriaId, subcategoriaId, pageable);
  }

  @Override
  public List<DonacionSegmentada> findVinculadasABeneficiarioYFiltrosBase(
      String beneficiarioId,
      String categoriaId,
      String subcategoriaId
  ) {
    return jpaRepository.findVinculadasABeneficiarioYFiltrosBase(beneficiarioId, categoriaId, subcategoriaId);
  }

  @Override
  public List<DonacionSegmentada> findAll(Specification<DonacionSegmentada> specification) {
    return jpaRepository.findAll(specification);
  }
}