package ar.edu.utn.frba.ddsi.incentivos.events.listeners;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.DonacionCreadaEvent;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.DonacionEntregadaEvent;
import ar.edu.utn.frba.ddsi.incentivos.events.dtos.entrantes.DonanteCreadoEvent;
import ar.edu.utn.frba.ddsi.incentivos.services.DonantesService;
import ar.edu.utn.frba.ddsi.incentivos.services.LudificacionService;
import ar.edu.utn.frba.ddsi.incentivos.services.MetricasService;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = "${tpa.incentivos.queues.donaciones}")
public class DonacionesEventListener {
  private final DonantesService donantesService;
  private final LudificacionService ludificacionService;
  private final MetricasService metricasService;

  public DonacionesEventListener(
      DonantesService donantesService,
      LudificacionService ludificacionService,
      MetricasService metricasService
  ) {
    this.donantesService = donantesService;
    this.ludificacionService = ludificacionService;
    this.metricasService = metricasService;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @RabbitHandler
  public void procesarDonanteCreado(DonanteCreadoEvent event) {
    donantesService.crearDonante(event);
  }

  @RabbitHandler
  public void procesarDonacionCreada(DonacionCreadaEvent event) {
    EventoDonacion eventoDonacion = new EventoDonacion(
        event.donacionId(),
        event.donanteId(),
        null,
        event.categoria(),
        event.cantidadBienes(),
        false,
        event.fechaHoraDonacionCreacion()
    );

    ludificacionService.procesarEventoDonacion(eventoDonacion);
    metricasService.registrarEvento(eventoDonacion);
  }

  @RabbitHandler
  public void procesarDonacionEntregada(DonacionEntregadaEvent event) {
    System.out.println("=== DEBUG DonacionesEventListener.procesarDonacionEntregada ===");
    System.out.println("donacionId: " + event.donacionId());
    System.out.println("donanteId: " + event.donanteId());
    System.out.println("beneficiarioId: " + event.beneficiarioId());
    System.out.println("categoria: " + event.categoria());
    System.out.println("cantidadBienes: " + event.cantidadBienes());
    System.out.println("fechaHoraDonacionEntrega: " + event.fechaHoraDonacionEntrega());

    EventoDonacion eventoDonacion = new EventoDonacion(
        event.donacionId(),
        event.donanteId(),
        event.beneficiarioId(),
        event.categoria(),
        event.cantidadBienes(),
        true,
        event.fechaHoraDonacionEntrega()
    );

    System.out.println("EventoDonacion creado - exitosa: " + eventoDonacion.exitosa());
    System.out.println("EventoDonacion creado - beneficiarioId: " + eventoDonacion.beneficiarioId());

    ludificacionService.procesarEventoDonacion(eventoDonacion);
    metricasService.registrarEvento(eventoDonacion);

    System.out.println("=== FIN DEBUG DonacionesEventListener ===");
  }
}
