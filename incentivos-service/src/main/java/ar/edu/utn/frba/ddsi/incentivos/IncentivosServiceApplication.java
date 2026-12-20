package ar.edu.utn.frba.ddsi.incentivos;

import ar.edu.utn.frba.ddsi.incentivos.entities.categorias.CategoriaDonante;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Insignia;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.Mision;
import ar.edu.utn.frba.ddsi.incentivos.entities.misiones.TipoMision;
import ar.edu.utn.frba.ddsi.incentivos.repositories.CategoriasRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.InsigniasRepository;
import ar.edu.utn.frba.ddsi.incentivos.repositories.MisionesRepository;
import ar.edu.utn.frba.ddsi.incentivos.services.DonantesService;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication(exclude = { UserDetailsServiceAutoConfiguration.class })
public class IncentivosServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(IncentivosServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(
        CategoriasRepository categoriasRepo,
        InsigniasRepository insigniasRepository,
        MisionesRepository misionesRepository,
        DonantesService donantesService) {

        return args -> {
            if (!categoriasRepo.findAll().isEmpty()) {
                System.out.println("⏭️ [INIT] Los datos iniciales de Ludificación ya existen. Omitiendo carga.");
                return;
            }
            System.out.println("🚀 [INIT] Cuestionando e iniciando el ecosistema de Ludificación...");

            System.out.println("🏅 [INIT] Forjando insignias en la base de datos...");
            Insignia insigniaBronce = insigniasRepository.save(new Insignia("Iniciación Cooperativa", "Otorgada por completar la etapa de Bronce", "/foto-1"));
            Insignia insigniaPlata = insigniasRepository.save(new Insignia("Filántropo de Élite", "Otorgada por dominar la etapa de Plata", "/foto-2"));

            System.out.println("🥈 [INIT] Configurando Categoría PLATA y sus misiones...");
            Mision m4 = misionesRepository.save(new Mision("Cazador de Rubros", "Donar en 3 categorías distintas", 3, insigniaPlata, TipoMision.COMPLETITUD, null));
            // Mision m3 = misionesRepository.save(new Mision("Donante de Fierro", "Mantener racha por 2 meses seguidos", 2, insigniaPlata, TipoMision.RACHA, m4));
            CategoriaDonante categoriaPlata = categoriasRepo.save(new CategoriaDonante("Plata", List.of(m4), null));

            System.out.println("🥉 [INIT] Configurando Categoría BRONCE y sus misiones...");
            // Mision m2 = misionesRepository.save(new Mision("Efectividad Pura", "Lograr 5 donaciones exitosas", 5, insigniaBronce, TipoMision.DONACIONES_EXITOSAS, m3));
            Mision m1 = misionesRepository.save(new Mision("Primeros Pasos", "Aportar un total de 10 bienes", 10, insigniaBronce, TipoMision.HABIL_DONADOR, null));
            CategoriaDonante categoriaBronce = categoriasRepo.save(new CategoriaDonante("Bronce", List.of(m1), categoriaPlata));
        };
    }

}
