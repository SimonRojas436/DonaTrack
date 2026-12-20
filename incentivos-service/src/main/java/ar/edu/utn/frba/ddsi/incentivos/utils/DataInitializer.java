/*package ar.edu.utn.frba.ddsi.incentivos.config;

import ar.edu.utn.frba.ddsi.incentivos.dtos.donantes.DonanteCreateRequest;
import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.CategoriaDonante;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Donante;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.Progreso;
import ar.edu.utn.frba.ddsi.incentivos.entities.donantes.donaciones.Donacion;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Insignia;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.TipoMision;
import ar.edu.utn.frba.ddsi.incentivos.repositories.CategoriasRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.DonacionesRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.DonantesRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.InsigniasRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.MisionesRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.ProgresosRepository;
import ar.edu.utn.frba.ddsi.incentivos.services.DonantesService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer implements CommandLineRunner {

  private final CategoriasRepository categoriasRepo;
  private final InsigniasRepository insigniasRepository;
  private final MisionesRepository misionesRepository;
  private final DonantesService donantesService;
  private final DonacionesRepository donacionesRepository;
  private final ProgresosRepository progresosRepository;
  private final DonantesRepository donantesRepository;

  public DataInitializer(
      CategoriasRepository categoriasRepo,
      InsigniasRepository insigniasRepository,
      MisionesRepository misionesRepository,
      DonantesService donantesService,
      DonacionesRepository donacionesRepository,
      ProgresosRepository progresosRepository,
      DonantesRepository donantesRepository
  ) {
    this.categoriasRepo = categoriasRepo;
    this.insigniasRepository = insigniasRepository;
    this.misionesRepository = misionesRepository;
    this.donantesService = donantesService;
    this.donacionesRepository = donacionesRepository;
    this.progresosRepository = progresosRepository;
    this.donantesRepository = donantesRepository;
  }

  @Override
  @Transactional // <-- Mantiene la sesión de Hibernate abierta durante todo el script de inicio
  public void run(String... args) throws Exception {
    System.out.println("🚀 [INIT] Cuestionando e iniciando el ecosistema de Ludificación...");

    System.out.println("🏅 [INIT] Forjando insignias en la base de datos...");
    Insignia insigniaBronce = insigniasRepository.save(new Insignia("Iniciación Cooperativa", "Otorgada por completar la etapa de Bronce", "/foto-1"));
    Insignia insigniaPlata = insigniasRepository.save(new Insignia("Filántropo de Élite", "Otorgada por dominar la etapa de Plata", "/foto-2"));

    System.out.println("🥈 [INIT] Configurando Categoría PLATA y sus misiones...");
    Mision m4 = misionesRepository.save(new Mision("Cazador de Rubros", "Donar en 3 categorías distintas", 3, insigniaPlata, TipoMision.COMPLETITUD, null));
    Mision m3 = misionesRepository.save(new Mision("Donante de Fierro", "Mantener racha por 2 meses seguidos", 2, insigniaPlata, TipoMision.RACHA, m4));
    CategoriaDonante categoriaPlata = categoriasRepo.save(new CategoriaDonante("Plata", List.of(m3, m4), null));

    System.out.println("🥉 [INIT] Configurando Categoría BRONCE y sus misiones...");
    Mision m1 = misionesRepository.save(new Mision("Primeros Pasos", "Aportar un total de 10 bienes", 10, insigniaBronce, TipoMision.HABIL_DONADOR, null));
    CategoriaDonante categoriaBronce = categoriasRepo.save(new CategoriaDonante("Bronce", List.of(m1), categoriaPlata));

    System.out.println("👤 [INIT] Registrando usuario de pruebas...");
    donantesService.crearDonante(new DonanteCreateRequest("d1", "juan"));

    // 1. Recuperar la entidad Donante REAL (la sesión sigue abierta por @Transactional)
    Donante donantePersistido = donantesRepository.findById("d1")
        .orElseThrow(() -> new RuntimeException("Donante no encontrado"));

    // 2. Guardar la donación
    donacionesRepository.save(
        new Donacion("1", donantePersistido, "b1", "Agua", 9, false, LocalDateTime.now(), LocalDateTime.now())
    );

    // 3. Modificar el progreso directamente sobre la entidad dentro de la transacción
    Progreso progresoActual = donantePersistido.getProgresoActual();
    if (progresoActual != null) {
      progresoActual.actualizarCantidadActual(
          progresoActual.getCantidadActual() + 9,
          LocalDateTime.now()
      );
      progresosRepository.save(progresoActual);
    }

    System.out.println("✅ [INIT] ¡Ecosistema cargado y Progreso actualizado a 9/10!");
  }
}*/