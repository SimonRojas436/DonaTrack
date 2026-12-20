package ar.edu.utn.frba.ddsi.donaciones.entities.bienes;

import ar.edu.utn.frba.ddsi.donaciones.entities.categorias.Subcategoria;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "bien")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Bien {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "nombre", nullable = false, columnDefinition = "VARCHAR(100)")
  private String nombre;

  @Column(name = "descripcion", nullable = false, columnDefinition = "TEXT")
  private String descripcion;

  @Column(name = "marca", nullable = false, columnDefinition = "VARCHAR(255)")
  private String marca;

  @Column(name = "fecha_vencimiento", nullable = true, columnDefinition = "DATE")
  private LocalDate fechaVencimiento;

  @Enumerated(EnumType.STRING)
  @Column(name = "estado", nullable = true)
  private EstadoBien estado;

  @Column(name = "cantidad", nullable = false, columnDefinition = "INT")
  private int cantidad = 0;

  @Column(name = "peso_kg", nullable = false, columnDefinition = "DOUBLE")
  private double pesoKg;

  @Column(name = "volumen_m3", nullable = false, columnDefinition = "DOUBLE")
  private double volumenM3;

  @Setter
  @Column(name = "url_foto", nullable = true, columnDefinition = "VARCHAR(512)")
  private String urlFoto;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "subcategoria_id", nullable = false)
  private Subcategoria subcategoria;

  public Bien(
      String nombre,
      String descripcion,
      String marca,
      LocalDate fechaVencimiento,
      EstadoBien estado,
      int cantidad,
      String urlFoto,
      Subcategoria subcategoria
  ) {
    this.id = null;
    setNombre(nombre);
    setSubcategoria(subcategoria);
    setDescripcion(descripcion);
    setMarca(marca);
    setCantidad(cantidad);
    setUrlFoto(urlFoto);
    setFechaVencimiento(fechaVencimiento);
    setEstado(estado);
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setNombre(String nuevoNombre) {
    Assert.hasText(nuevoNombre, "La descripción del bien no puede estar vacía");
    this.nombre = nuevoNombre;
  }

  public void setSubcategoria(Subcategoria nuevaSubcategoria) {
    Assert.notNull(nuevaSubcategoria, "La subcategoría es obligatoria para clasificar el bien");
    this.subcategoria = nuevaSubcategoria;
  }

  public void setDescripcion(String nuevaDescripcion) {
    Assert.hasText(nuevaDescripcion, "La descripción del bien no puede estar vacía");
    this.descripcion = nuevaDescripcion;
  }

  public void setMarca(String nuevaMarca) {
    Assert.hasText(nuevaMarca, "La marca del bien es obligatoria");
    this.marca = nuevaMarca;
  }

  public void setCantidad(int nuevaCantidad) {
    Assert.isTrue(nuevaCantidad > 0, "La cantidad del bien debe ser mayor a cero");
    this.cantidad = nuevaCantidad;
  }

  public void setPesoKg(double nuevoPeso) {
    Assert.isTrue(nuevoPeso >= 0, "El peso en kg no puede ser negativo");
    this.pesoKg = nuevoPeso;
  }

  public void setVolumenM3(double nuevoVolumen) {
    Assert.isTrue(nuevoVolumen >= 0, "El volumen en m3 no puede ser negativo");
    this.volumenM3 = nuevoVolumen;
  }

  public void setFechaVencimiento(LocalDate nuevaFecha) {
    Assert.isTrue(!this.subcategoria.isPerecedera() || nuevaFecha != null,
        "La fechaHoraDonacionCreacion de vencimiento es obligatoria para bienes perecederos");
    if (this.subcategoria.isPerecedera() && nuevaFecha != null) {
      Assert.isTrue(nuevaFecha.isAfter(LocalDate.now()),
          "La fecha de vencimiento debe ser posterior a la fecha actual");
    }
    this.fechaVencimiento = nuevaFecha;
  }

  public void setEstado(EstadoBien nuevoEstado) {
    Assert.isTrue(this.subcategoria.isPerecedera() || nuevoEstado != null,
        "El estado del bien es obligatorio para productos no perecederos");
    this.estado = nuevoEstado;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public double getPesoTotalKg() {
    return this.pesoKg * this.cantidad;
  }

  public double getVolumenTotalM3() {
    return this.volumenM3 * this.cantidad;
  }
}
