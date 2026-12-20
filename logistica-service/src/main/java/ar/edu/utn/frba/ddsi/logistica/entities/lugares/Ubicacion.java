package ar.edu.utn.frba.ddsi.logistica.entities.lugares;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Ubicacion {
  private double latitud;
  private double longitud;
  private String direccion;

  public Ubicacion(
      double latitud,
      double longitud,
      String direccion
  ) {
    setLatitud(latitud);
    setLongitud(longitud);
    setDireccion(direccion);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setLatitud(double latitud) {
    Assert.isTrue(latitud >= -90 && latitud <= 90, "La latitud debe estar entre -90 y 90 grados");
    this.latitud = latitud;
  }

  public void setLongitud(double longitud) {
    Assert.isTrue(longitud >= -180 && longitud <= 180, "La longitud debe estar entre -180 y 180 grados");
    this.longitud = longitud;
  }

  public void setDireccion(String direccion) {
    Assert.hasText(direccion, "La dirección es obligatoria");
    this.direccion = direccion;
  }
}
