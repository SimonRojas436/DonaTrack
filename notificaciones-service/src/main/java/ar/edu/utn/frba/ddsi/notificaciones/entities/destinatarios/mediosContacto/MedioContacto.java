package ar.edu.utn.frba.ddsi.notificaciones.entities.destinatarios.mediosContacto;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;

@Getter
@Entity
@Table(name = "medio_contacto")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MedioContacto {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo", nullable = false)
  private TipoContacto tipo;

  @Column(name = "valor", nullable = false, columnDefinition = "VARCHAR(255)")
  private String valor;

  @Column(name = "predeterminado", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean predeterminado = false;

  @Column(name = "eliminado", nullable = false, columnDefinition = "TINYINT(1)")
  private boolean eliminado = false;

  public MedioContacto(
      String valor,
      TipoContacto tipo
  ) {
    setValor(valor);
    setTipo(tipo);
    this.predeterminado = false;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setTipo(TipoContacto tipo) {
    Assert.notNull(tipo, "El tipo de contacto es obligatorio");
    this.tipo = tipo;
  }

  public void setValor(String valor) {
    Assert.hasText(valor, "El medio de contacto es obligatoria");
    this.valor = valor;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void eliminar() {
    this.eliminado = true;
  }

  public void marcarPredeterminado() {
    this.predeterminado = true;
  }

  public void desmarcarPredeterminado() {
    this.predeterminado = false;
  }
}
