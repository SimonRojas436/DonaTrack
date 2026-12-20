package ar.edu.utn.frba.ddsi.incentivos.services.impl;

import ar.edu.utn.frba.ddsi.incentivos.adapters.PublicadorRankingAdapter;
import ar.edu.utn.frba.ddsi.incentivos.dtos.ranking.RankingMensualResponse;
import ar.edu.utn.frba.ddsi.incentivos.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.incentivos.mappers.RankingMensualMapper;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import ar.edu.utn.frba.ddsi.incentivos.entities.rankings.GeneradorRankingMensual;
import ar.edu.utn.frba.ddsi.incentivos.entities.rankings.RankingMensual;
import ar.edu.utn.frba.ddsi.incentivos.repositories.ProgresosRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.RankingMensualRepository;
import ar.edu.utn.frba.ddsi.incentivos.services.RankingMensualService;
import java.time.LocalTime;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RankingMensualServiceImpl implements RankingMensualService {
  private final RankingMensualRepository rankingMensualRepository;
  private final ProgresosRepository progresosRepository;
  private final GeneradorRankingMensual generadorRankingMensual;
  private final PublicadorRankingAdapter publicadorRankingAdapter;
  private final RankingMensualMapper rankingMensualMapper;

  public RankingMensualServiceImpl(
      RankingMensualRepository rankingMensualRepository,
      ProgresosRepository progresosRepository,
      GeneradorRankingMensual generadorRankingMensual ,
      PublicadorRankingAdapter publicadorRankingAdapter,
      RankingMensualMapper rankingMensualMapper
  ) {
    this.rankingMensualRepository = rankingMensualRepository;
    this.progresosRepository = progresosRepository;
    this.generadorRankingMensual = generadorRankingMensual;
    this.publicadorRankingAdapter = publicadorRankingAdapter;
    this.rankingMensualMapper = rankingMensualMapper;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public void crearRankingMensual(YearMonth periodo) {
    List<Progreso> progresosMes = progresosRepository.findByCompletadoTrueAndFechaCompletadoBetween(
        periodo.atDay(1).atStartOfDay(),
        periodo.atEndOfMonth().atTime(LocalTime.MAX)
    );
    Map<Donante, List<Mision>> misionesCompletadasMesDonante = progresosMes.stream()
        .collect(Collectors.groupingBy(
            Progreso::getDonante,
            Collectors.mapping(Progreso::getMision, Collectors.toList())
        ));

    RankingMensual rankingMensual = generadorRankingMensual.obtenerRanking(misionesCompletadasMesDonante, periodo);
    RankingMensual rankingMensualGuardado = rankingMensualRepository.save(rankingMensual);

    log.info("🏆 Ranking mensual del período {} generado exitosamente con {} posiciones.", periodo, rankingMensualGuardado.getPosiciones().size());

    publicadorRankingAdapter.publicarRanking(rankingMensualGuardado);
  }

  @Override
  public RankingMensualResponse obtenerRankingActual() {
    return rankingMensualRepository.findFirstByOrderByPeriodoDesc()
        .map(rankingMensualMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró ningún ranking mensual"));
  }

  @Override
  public RankingMensualResponse obtenerRankingPorPeriodo(YearMonth periodo) {
    return rankingMensualRepository.findByPeriodo(periodo)
        .map(rankingMensualMapper::toResponse)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró ranking mensual para el período: " + periodo));
  }

  @Override
  public Page<RankingMensualResponse> obtenerRankings(Pageable pageable) {
    return rankingMensualRepository.findAllByOrderByPeriodoDesc(pageable)
        .map(rankingMensualMapper::toResponse);
  }
}
