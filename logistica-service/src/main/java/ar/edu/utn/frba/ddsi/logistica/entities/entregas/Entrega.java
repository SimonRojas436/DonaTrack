package ar.edu.utn.frba.ddsi.logistica.entities.entregas;

import ar.edu.utn.frba.ddsi.logistica.exceptions.BusinessRuleException;
import ar.edu.utn.frba.ddsi.logistica.entities.camiones.Camion;
import ar.edu.utn.frba.ddsi.logistica.entities.lugares.Destino;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.util.Assert;

@Getter
@Document(collection = "entrega")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Entrega {

  @Id
  private String id;

  private java.time.LocalDateTime fechaCreacion;

  private String donacionId;

  private String donanteId;

  private Destino destino;

  private EstadoEntrega estadoEntrega;

  private double pesoKg;

  private double volumenM3;

  @DocumentReference
  private Camion camion;

  private List<String> urlFotos;

  public Entrega(
      String donacionId,
      String donanteId,
      Destino destino,
      double pesoKg,
      double volumenM3
  ) {
    this.id = null;
    this.fechaCreacion = java.time.LocalDateTime.now();
    this.donacionId = donacionId;
    this.donanteId = donanteId;
    this.destino = destino;
    this.estadoEntrega = EstadoEntrega.PENDIENTE;
    this.pesoKg = pesoKg;
    this.volumenM3 = volumenM3;
    this.camion = null;
    this.urlFotos = null;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void setCamion (Camion camion) {
    Assert.notNull(camion, "El camion de la entrega no puede ser nulo");
    this.camion = camion;
  }

  public void setUrlFotos(List<String> urlFotos) {
    Assert.notEmpty(urlFotos, "La lista de fotos comprobantes no puede estar vacía");
    this.urlFotos = urlFotos;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void enviarAPlanificar() {
    if (this.estadoEntrega != EstadoEntrega.PENDIENTE) {
      throw new BusinessRuleException("Solo se pueden mandar a planificar entregas que estén PENDIENTES");
    }
    this.estadoEntrega = EstadoEntrega.EN_PLANIFICACION;
  }

  public void prepararParaEntrega(Camion camion) {
    if (this.estadoEntrega != EstadoEntrega.EN_PLANIFICACION) {
      throw new BusinessRuleException("Solo se pueden preparar entregas que estén en proceso de PLANIFICACION");
    }
    setCamion(camion);
    this.estadoEntrega = EstadoEntrega.LISTA_PARA_ENTREGAR;
  }

  public void rebotarDePlanificacion() {
    if (this.estadoEntrega != EstadoEntrega.EN_PLANIFICACION) {
      throw new BusinessRuleException("Solo se pueden rebotar entregas que estén en proceso de PLANIFICACION");
    }
    this.estadoEntrega = EstadoEntrega.PENDIENTE;
    this.camion = null;
  }

  public void iniciarRuta(String patenteCamion) {
    if (this.estadoEntrega != EstadoEntrega.LISTA_PARA_ENTREGAR) {
      throw new BusinessRuleException("No se puede marcar como EN_TRASLADO una entrega que no esté PENDIENTE");
    }
    validarCamion(patenteCamion);
    this.estadoEntrega = EstadoEntrega.EN_TRASLADO;
  }

  public void registrarExitoEntrega(List<String> urlFotos) {
    if (this.estadoEntrega != EstadoEntrega.EN_TRASLADO) {
      throw new BusinessRuleException("Solo se puede marcar como ENTREGADA las entregas EN_TRASLADO");
    }
    this.estadoEntrega = EstadoEntrega.ENTREGADA;
    setUrlFotos(urlFotos);
    this.camion = null;
  }

  public void registrarFalloEntrega() {
    if (this.estadoEntrega != EstadoEntrega.EN_TRASLADO) {
      throw new BusinessRuleException("No se puede marcar como NO_RECIBIDA una entrega que no esté EN_TRASLADO");
    }
    this.estadoEntrega = EstadoEntrega.NO_RECIBIDA;
    this.camion = null;
  }

  public void replanificar() {
    if (this.estadoEntrega != EstadoEntrega.NO_RECIBIDA) {
      throw new BusinessRuleException("Solo las entregas NO_RECIBIDAS pueden regresar al estado PENDIENTE");
    }
    this.estadoEntrega = EstadoEntrega.PENDIENTE;
    this.camion = null;
  }

  public void validarCamion(String patenteCamion) {
    if (this.camion == null) { throw new BusinessRuleException("La entrega no tiene ningún camión asignado."); }
    Assert.hasText(patenteCamion, "La patente a verificar no puede estar vacía.");

    if (!this.camion.getPatente().equalsIgnoreCase(patenteCamion)) {
      throw new BusinessRuleException(String.format(
          "El camión con patente '%s' no está autorizado para esta entrega. El asignado es '%s'.",
          patenteCamion,
          this.camion.getPatente()
      ));
    }
  }
}
