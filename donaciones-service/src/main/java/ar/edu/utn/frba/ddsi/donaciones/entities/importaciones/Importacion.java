package ar.edu.utn.frba.ddsi.donaciones.entities.importaciones;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "importacion")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Importacion {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name = "nombre_archivo", nullable = false, columnDefinition = "VARCHAR(255)")
  private String nombreArchivo;

  @Column(name = "ruta_archivo", nullable = false, columnDefinition = "TEXT")
  private String rutaArchivo;

  @Column(name = "procesada", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean procesada = false;

  @Column(name = "fecha_creacion", nullable = false, columnDefinition = "DATETIME")
  private LocalDateTime fechaCreacion;

  @Column(name = "fecha_procesamiento", nullable = true, columnDefinition = "DATETIME")
  private LocalDateTime fechaProcesamiento;

  public Importacion(
      String nombreArchivo,
      String rutaArchivo
  ) {
    this.id = null;
    setNombreArchivo(nombreArchivo);
    setRutaArchivo(rutaArchivo);
    this.procesada = false;
    this.fechaCreacion = LocalDateTime.now();
    this.fechaProcesamiento = null;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setNombreArchivo(String nombreArchivo) {
    Assert.hasText(nombreArchivo, "El nombre del archivo no puede estar vacío");
    this.nombreArchivo = nombreArchivo;
  }

  public void setRutaArchivo(String rutaArchivo) {
    Assert.hasText(rutaArchivo, "La ruta del archivo no puede estar vacía");
    this.rutaArchivo = rutaArchivo;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void marcarComoProcesada() {
    this.procesada = true;
    this.fechaProcesamiento = LocalDateTime.now();
  }
}
