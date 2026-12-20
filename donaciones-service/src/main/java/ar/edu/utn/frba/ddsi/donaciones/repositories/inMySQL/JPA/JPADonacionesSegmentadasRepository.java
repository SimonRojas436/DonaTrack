package ar.edu.utn.frba.ddsi.donaciones.repositories.inMySQL.JPA;

import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.estados.EstadoDonacion;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JPADonacionesSegmentadasRepository extends JpaRepository<DonacionSegmentada, String>, JpaSpecificationExecutor<DonacionSegmentada> {

  List<DonacionSegmentada> findByEstado(EstadoDonacion estado);

  Page<DonacionSegmentada> findByEstado(EstadoDonacion estado, Pageable pageable);

  @Query("""
      SELECT ds FROM DonacionSegmentada ds
      JOIN ds.cambiosDeEstado ce
      WHERE ds.estado = 'ENTREGADA'
        AND ce.estado = 'ENTREGADA'
      GROUP BY ds
      ORDER BY MAX(ce.fecha) DESC, ds.fechaHoraCreacion DESC
      """)
  List<DonacionSegmentada> findEntregadasRecientes(Pageable pageable);

  @Query("""
      SELECT DISTINCT ds FROM DonacionSegmentada ds
      JOIN ds.bienes b
      WHERE ds.estado = 'EN_DEPOSITO'
        AND b.fechaVencimiento IS NOT NULL
        AND b.fechaVencimiento <= :fechaActual
      """)
  Page<DonacionSegmentada> findDonacionesSegmentadasEnDepositoVencidas(
      @Param("fechaActual") LocalDate fechaActual,
      Pageable pageable
  );

  @Query("""
      SELECT ds FROM DonacionSegmentada ds
      WHERE ds.donacionTotal.donante.id = :donanteId
        AND (:estado IS NULL OR ds.estado = :estado)
        AND (:categoriaId IS NULL OR ds.subcategoria.categoria.id = :categoriaId)
        AND (:subcategoriaId IS NULL OR ds.subcategoria.id = :subcategoriaId)
      """)
  Page<DonacionSegmentada> findByDonanteYFiltros(
      @Param("donanteId") String donanteId,
      @Param("estado") EstadoDonacion estado,
      @Param("categoriaId") String categoriaId,
      @Param("subcategoriaId") String subcategoriaId,
      Pageable pageable
  );

  @Query("""
      SELECT DISTINCT d FROM DonacionSegmentada d
      LEFT JOIN FETCH d.historialAsignaciones h
      LEFT JOIN FETCH d.necesidadSatisfecha n
      LEFT JOIN FETCH n.entidadBeneficiaria
      WHERE (
          (n IS NOT NULL AND n.entidadBeneficiaria.id = :beneficiarioId)
          OR h.beneficiarioId = :beneficiarioId
      )
      AND (:categoriaId IS NULL OR d.subcategoria.categoria.id = :categoriaId)
      AND (:subcategoriaId IS NULL OR d.subcategoria.id = :subcategoriaId)
      ORDER BY d.fechaHoraCreacion DESC
      """)
  List<DonacionSegmentada> findVinculadasABeneficiarioYFiltrosBase(
      @Param("beneficiarioId") String beneficiarioId,
      @Param("categoriaId") String categoriaId,
      @Param("subcategoriaId") String subcategoriaId
  );

  @Query("SELECT d FROM DonacionSegmentada d " +
      "WHERE d.necesidadSatisfecha.entidadBeneficiaria.id = :beneficiarioId " +
      "AND (:estado IS NULL OR d.estado = :estado) " +
      "AND (:categoriaId IS NULL OR d.subcategoria.categoria.id = :categoriaId) " +
      "AND (:subcategoriaId IS NULL OR d.subcategoria.id = :subcategoriaId)")
  Page<DonacionSegmentada> findByBeneficiarioIdAndFiltros(
      @Param("beneficiarioId") String beneficiarioId,
      @Param("estado") EstadoDonacion estado,
      @Param("categoriaId") String categoriaId,
      @Param("subcategoriaId") String subcategoriaId,
      Pageable pageable
  );
}