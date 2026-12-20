package ar.edu.utn.frba.ddsi.incentivos.mappers;

import ar.edu.utn.frba.ddsi.incentivos.dtos.ranking.DonanteRankingResponse;
import ar.edu.utn.frba.ddsi.incentivos.dtos.ranking.RankingMensualResponse;
import ar.edu.utn.frba.ddsi.incentivos.entities.rankings.DonanteRanking;
import ar.edu.utn.frba.ddsi.incentivos.entities.rankings.RankingMensual;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RankingMensualMapper {

  @Mapping(target = "donanteId", source = "donante.id")
  @Mapping(target = "nombreDonante", source = "donante.nombre")
  DonanteRankingResponse toDonanteRankingResponse(DonanteRanking donanteRanking);

  @Mapping(target = "periodo", expression = "java(rankingMensual.getPeriodo() != null ? rankingMensual.getPeriodo().toString() : null)")
  RankingMensualResponse toResponse(RankingMensual rankingMensual);
}