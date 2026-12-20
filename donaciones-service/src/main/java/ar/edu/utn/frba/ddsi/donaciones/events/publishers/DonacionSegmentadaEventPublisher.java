package ar.edu.utn.frba.ddsi.donaciones.events.publishers;

import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonacionAsignadaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonacionCreadaEvent;
import ar.edu.utn.frba.ddsi.donaciones.events.dtos.salientes.DonacionEntregadaEvent;
import ar.edu.utn.frba.ddsi.donaciones.entities.donaciones.DonacionSegmentada;
import java.time.LocalDateTime;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class DonacionSegmentadaEventPublisher {
  private final ApplicationEventPublisher eventPublisher;

  public DonacionSegmentadaEventPublisher(
      ApplicationEventPublisher eventPublisher
  ) {
    this.eventPublisher = eventPublisher;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void publicarDonacionCreada(DonacionSegmentada donacionSegmentada) {
    eventPublisher.publishEvent(new DonacionCreadaEvent(
        donacionSegmentada.getId(),
        donacionSegmentada.getDonacionTotal().getDonante().getId(),
        donacionSegmentada.getSubcategoria().getCategoria().getNombre(),
        donacionSegmentada.obtenerCantidadBienes(),
        donacionSegmentada.getDonacionTotal().getFechaHoraCreacion()
    ));
  }

  public void publicarDonacionAsignada(DonacionSegmentada donacionSegmentada) {
    eventPublisher.publishEvent(new DonacionAsignadaEvent(
        donacionSegmentada.getId(),
        donacionSegmentada.getNecesidadSatisfecha().getId(),
        donacionSegmentada.getDonacionTotal().getDonante().getId(),
        donacionSegmentada.getNecesidadSatisfecha().getEntidadBeneficiaria().getId(),
        donacionSegmentada.getPesoKg(),
        donacionSegmentada.getVolumenM3(),
        donacionSegmentada.getNecesidadSatisfecha().getEntidadBeneficiaria().getDireccion(),
        donacionSegmentada.getNecesidadSatisfecha().getEntidadBeneficiaria().getLatitud(),
        donacionSegmentada.getNecesidadSatisfecha().getEntidadBeneficiaria().getLongitud(),
        donacionSegmentada.getFechaAsignacion()
    ));
  }

  public void publicarDonacionEntregada(DonacionSegmentada segmentada, LocalDateTime fechaHora) {
    System.out.println("=== DEBUG DonacionSegmentadaEventPublisher.publicarDonacionEntregada ===");
    System.out.println("segmentada.getId(): " + segmentada.getId());
    System.out.println("donanteId: " + segmentada.getDonacionTotal().getDonante().getId());
    System.out.println("beneficiarioId: " + segmentada.getNecesidadSatisfecha().getEntidadBeneficiaria().getId());
    System.out.println("categoria: " + segmentada.getSubcategoria().getCategoria().getNombre());
    System.out.println("cantidadBienes: " + segmentada.obtenerCantidadBienes());
    System.out.println("fechaHora: " + fechaHora);

    eventPublisher.publishEvent(new DonacionEntregadaEvent(
        segmentada.getId(),
        segmentada.getDonacionTotal().getDonante().getId(),
        segmentada.getNecesidadSatisfecha().getEntidadBeneficiaria().getId(),
        segmentada.getSubcategoria().getCategoria().getNombre(),
        segmentada.obtenerCantidadBienes(),
        fechaHora
    ));

    System.out.println("=== FIN DEBUG DonacionSegmentadaEventPublisher ===");
  }
}
