package ar.edu.utn.frba.ddsi.incentivos.entities.rankings;

import jakarta.persistence.*;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "ranking_mensual")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RankingMensual {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "periodo", nullable = false, columnDefinition = "VARCHAR(7)")
  private YearMonth periodo;

  @ElementCollection(fetch = FetchType.LAZY)
  @CollectionTable(name = "donante_ranking", joinColumns = @JoinColumn(name = "ranking_mensual_id", nullable = false))
  private List<DonanteRanking> posiciones = new ArrayList<>();

  public RankingMensual(
      YearMonth periodo,
      List<DonanteRanking> posiciones
  ) {
    this.id = null;
    setPeriodo(periodo);
    setPosiciones(posiciones);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setPeriodo(YearMonth periodo) {
    Assert.notNull(periodo, "El período del ranking mensual es obligatorio");
    this.periodo = periodo;
  }

  public void setPosiciones(List<DonanteRanking> posiciones) {
    Assert.notNull(posiciones, "La lista de posiciones del ranking no puede ser nula");
    this.posiciones = posiciones;
  }
}
