package ar.edu.utn.frba.ddsi.logistica.entities.camiones;

import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.util.Assert;

@Getter
@Document(collection = "camion")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Camion {

  @Id
  private String id;

  private String patente;

  private double capacidadCargaKg;

  private double capacidadVolumenM3;

  private double alturaM;

  private boolean disponible;

  private Double latitudActual;

  private Double longitudActual;

  private LocalDateTime fechaUltimaActualizacion;

  private boolean eliminado;

  public Camion(
      String patente,
      double capacidadCargaKg,
      double capacidadVolumenM3,
      double alturaM
  ) {
    this.id = null;
    setPatente(patente);
    setCapacidadCargaKg(capacidadCargaKg);
    setCapacidadVolumenM3(capacidadVolumenM3);
    setAlturaM(alturaM);
    this.disponible = true;
    this.latitudActual = null;
    this.longitudActual = null;
    this.fechaUltimaActualizacion = null;
    this.eliminado = false;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setPatente(String patente) {
    Assert.hasText(patente, "La Patente del camión es obligatoria");
    this.patente = patente.trim().toUpperCase();
  }
  
  public void setCapacidadCargaKg(double capacidadCargaKg) {
    Assert.isTrue(capacidadCargaKg > 0, "La capacidad de carga debe ser mayor a cero");
    this.capacidadCargaKg = capacidadCargaKg;
  }

  public void setCapacidadVolumenM3(double capacidadVolumenM3) {
    Assert.isTrue(capacidadVolumenM3 > 0, "La capacidad de volumen debe ser mayor a cero");
    this.capacidadVolumenM3 = capacidadVolumenM3;
  }

  public void setAlturaM(double alturaM) {
    Assert.isTrue(alturaM > 0, "La altura debe ser mayor a cero");
    this.alturaM = alturaM;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void eliminar() {
    this.eliminado = true;
  }

  public void actualizar(
      String nuevaPatente,
      double nuevaCapacidadCargaKg,
      double nuevaCapacidadVolumenM3,
      double nuevaAlturaM
  ) {
    setPatente(nuevaPatente);
    setCapacidadCargaKg(nuevaCapacidadCargaKg);
    setCapacidadVolumenM3(nuevaCapacidadVolumenM3);
    setAlturaM(nuevaAlturaM);
  }

  public void marcarComoDisponible() {
    this.disponible = true;
    this.latitudActual = null;
    this.longitudActual = null;
    this.fechaUltimaActualizacion = null;
  }

  public void marcarComoNoDisponible() {
    this.disponible = false;
  }

  public void actualizarUbicacion(double latitud, double longitud, LocalDateTime timestamp) {
    Assert.isTrue(latitud >= -90 && latitud <= 90, "La latitud debe estar entre -90 y 90 grados");
    Assert.isTrue(longitud >= -180 && longitud <= 180, "La longitud debe estar entre -180 y 180 grados");
    Assert.notNull(timestamp, "El timestamp de la ubicación es obligatorio");

    if (this.fechaUltimaActualizacion == null || timestamp.isAfter(this.fechaUltimaActualizacion)) {
      this.latitudActual = latitud;
      this.longitudActual = longitud;
      this.fechaUltimaActualizacion = timestamp;
    }
  }
}
