package ar.edu.utn.frba.ddsi.donaciones.entities.asignadores;

import ar.edu.utn.frba.ddsi.donaciones.entities.beneficiarios.Necesidad;
import ar.edu.utn.frba.ddsi.donaciones.entities.bienes.Bien;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import lombok.Getter;
import org.apache.commons.text.similarity.LevenshteinDistance;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

@Getter
@Component
public class AlgoritmoCompatibilidadSemantica implements AlgoritmoAsignacion {
  private double pesoSimilitudTextual;
  private double pesoCoberturaVolumen;
  private double pesoTipo;
  private final LevenshteinDistance levenshteinDistance;

  public AlgoritmoCompatibilidadSemantica(
      @Value("${matchmaking.semantica.peso-textual}") double pesoSimilitudTextual,
      @Value("${matchmaking.semantica.peso-volumen}") double pesoCoberturaVolumen,
      @Value("${matchmaking.semantica.peso-tipo}") double pesoTipo
  ) {
    Assert.isTrue(Math.abs(pesoSimilitudTextual + pesoCoberturaVolumen + pesoTipo - 1.0) <= 1e-9,
        "La suma de los pesos de compatibilidad semántica debe dar 1.0");
    setPesoSimilitudTextual(pesoSimilitudTextual);
    setPesoCoberturaVolumen(pesoCoberturaVolumen);
    setPesoTipo(pesoTipo);
    this.levenshteinDistance = LevenshteinDistance.getDefaultInstance();
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setPesoSimilitudTextual(double pesoSimilitudTextual) {
    Assert.isTrue(pesoSimilitudTextual >= 0, "El peso de similitud textual no puede ser negativo");
    this.pesoSimilitudTextual = pesoSimilitudTextual;
  }

  public void setPesoCoberturaVolumen(double pesoCoberturaVolumen) {
    Assert.isTrue(pesoCoberturaVolumen >= 0, "El peso de cobertura de volumen no puede ser negativo");
    this.pesoCoberturaVolumen = pesoCoberturaVolumen;
  }

  public void setPesoTipo(double pesoTipo) {
    Assert.isTrue(pesoTipo >= 0, "El peso de tipo no puede ser negativo");
    this.pesoTipo = pesoTipo;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public TipoAlgoritmoAsignacion getTipo() {
    return TipoAlgoritmoAsignacion.COMPATIBILIDAD_SEMANTICA;
  }

  @Override
  public double calcularScore(DonacionSegmentada donacionSegmentada, Necesidad necesidad) {
    double similitudTextual = calcularSimilitudTextual(donacionSegmentada, necesidad);
    double coberturaVolumen = calcularCoberturaVolumen(donacionSegmentada, necesidad);
    double tipo = calcularCompatibilidadTipo(necesidad);

    return (pesoSimilitudTextual * Math.pow(similitudTextual, 2))
        + (pesoCoberturaVolumen * coberturaVolumen)
        + (pesoTipo * tipo);
  }

  private Double calcularSimilitudTextual(DonacionSegmentada donacionSegmentada, Necesidad necesidad) {
    String desc = necesidad.getDescripcion();

    return donacionSegmentada.getBienes().stream()
        .mapToDouble(b -> {
          String nombre = b.getNombre();
          int distLevenshtein = levenshteinDistance.apply(nombre, desc);

          return 1.0 - ((double) distLevenshtein / Math.max(1, Math.max(nombre.length(), desc.length())));
        })
        .average()
        .orElseThrow(() -> new IllegalStateException("La donación no tiene bienes"));
  }

  private Double calcularCoberturaVolumen(DonacionSegmentada donacionSegmentada, Necesidad necesidad) {
    double cantDonada = donacionSegmentada.getBienes().stream().mapToInt(Bien::getCantidad).sum();

    double cantRequerida = necesidad.getCantidadRequerida();
    Assert.isTrue(cantRequerida > 0, "La cantidad requerida debe ser mayor a cero");

    double r = cantDonada / cantRequerida;

    return (r <= 1.0) ? r : (1.0 / r);
  }

  private Double calcularCompatibilidadTipo(Necesidad necesidad) {
    Assert.notNull(necesidad.getTipoNecesidad(), "Tipo de necesidad es null");

    return switch (necesidad.getTipoNecesidad()) {
      case EXTRAORDINARIA -> 1.0;
      case RECURRENTE -> 0.5;
    };
  }
}

