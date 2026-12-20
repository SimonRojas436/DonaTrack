package ar.edu.utn.frba.ddsi.incentivos.entities.metricas;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import jakarta.persistence.*;
import java.time.YearMonth;
import java.util.HashSet;
import java.util.Set;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "metricas")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Metricas {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "donante_id", nullable = false)
  private Donante donante;

  @Column(name = "periodo", nullable = false, columnDefinition = "VARCHAR(7)")
  private YearMonth periodo;

  @Column(name = "cant_donaciones", nullable = false, columnDefinition = "INT")
  private int cantidadDonaciones = 0;

  @ElementCollection(fetch = FetchType.LAZY) // TODO: ELIMINAR
  @CollectionTable(name = "metricas_beneficiario_ayudado", joinColumns = @JoinColumn(name = "metricas_id", nullable = false))
  @Column(name = "beneficiario_id", nullable = false, columnDefinition = "VARCHAR(36)")
  private Set<String> beneficiariosAyudados = new HashSet<>();

  public Metricas(
      Donante donante,
      YearMonth periodo
  ) {
    this.id = null;
    setDonante(donante);
    setPeriodo(periodo);
    this.cantidadDonaciones = 0;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setDonante(Donante donante) {
    Assert.notNull(donante, "Las métricas deben estar asociadas a un donante obligatoriamente");
    this.donante = donante;
  }

  public void setPeriodo(YearMonth periodo) {
    Assert.notNull(periodo, "El período de las métricas no puede ser nulo");
    Assert.isTrue(!periodo.isAfter(YearMonth.now()), "No se pueden generar métricas para un período futuro");
    this.periodo = periodo;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void registrarDonacion() {
    this.cantidadDonaciones++;
  }

  public void registrarBeneficiario(String beneficiarioId) {
    if (beneficiarioId != null && !beneficiarioId.isBlank()) {
      this.beneficiariosAyudados.add(beneficiarioId);
    }
  }

  public int obetenerCantidadBeneficiariosAyudados() {
    return this.beneficiariosAyudados.size();
  }
}
