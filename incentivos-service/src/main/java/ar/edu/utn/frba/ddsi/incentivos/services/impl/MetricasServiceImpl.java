package ar.edu.utn.frba.ddsi.incentivos.services.impl;

import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.EventoDonacion;
import ar.edu.utn.frba.ddsi.incentivos.exceptions.ResourceNotFoundException;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.incentivos.entities.metricas.Metricas;
import ar.edu.utn.frba.ddsi.incentivos.repositories.DonantesRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.MetricasRepository;
import ar.edu.utn.frba.ddsi.incentivos.services.MetricasService;
import java.time.YearMonth;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MetricasServiceImpl implements MetricasService {
  private final MetricasRepository metricasRepository;
  private final DonantesRepository donantesRepository;

  public MetricasServiceImpl(
      MetricasRepository metricasRepository,
      DonantesRepository donantesRepository
  ) {
    this.metricasRepository = metricasRepository;
    this.donantesRepository = donantesRepository;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  @Transactional
  public void registrarEvento(EventoDonacion evento) {
    String donanteId = evento.donanteId();
    YearMonth periodo = YearMonth.from(evento.fechaHoraEventoDonacion());

    System.out.println("=== DEBUG MetricasServiceImpl.registrarEvento ===");
    System.out.println("donanteId: " + donanteId);
    System.out.println("periodo: " + periodo);
    System.out.println("evento.exitosa(): " + evento.exitosa());
    System.out.println("evento.beneficiarioId(): " + evento.beneficiarioId());

    Donante donante = donantesRepository.findById(donanteId)
        .orElseThrow(() -> new ResourceNotFoundException("No se encontró donante con ID: " + donanteId));

    Metricas metricas = metricasRepository.findByDonanteIdAndPeriodo(donanteId, periodo)
        .orElseGet(() -> new Metricas(donante, periodo));

    if (!evento.exitosa()) {
      metricas.registrarDonacion();
    } else {
      metricas.registrarBeneficiario(evento.beneficiarioId());
    }

    System.out.println("Metricas despues de registrar - cantidadDonaciones: " + metricas.getCantidadDonaciones());
    System.out.println("Metricas despues de registrar - beneficiariosAyudados: " + metricas.getBeneficiariosAyudados());
    System.out.println("Cantidad beneficiarios ayudados: " + metricas.obetenerCantidadBeneficiariosAyudados());

    metricasRepository.save(metricas);
    System.out.println("=== FIN DEBUG MetricasServiceImpl ===");
  }
}
