package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.DonantesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteHumanoCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteJuridicoCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.donantes.DonanteProfileDTO;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockDonantes implements DonantesAdapter {
  private final List<DonanteDTO> donantesMock = List.of(
      new DonanteDTO("donante-123", "humana", "Pérez", "dni", "faffa", "x"),
      new DonanteDTO("donante-456", "humana", "Gomez", "dni", "fafafa", "maria.gomez@gmail.com")
  );

  @Override
  public Optional<DonanteDTO> obtenerDonantePorEmail(String email) {
    System.out.println("=== EJECUTANDO MOCK DONANTES ===");
    System.out.println("Buscando email: [" + email + "]");
    return donantesMock.stream()
        .filter(d -> d.email().equalsIgnoreCase(email.trim()))
        .findFirst();
  }

  @Override
  public DonanteProfileDTO obtenerPerfilDonante(String usuarioId) {
    System.out.println("=== EJECUTANDO MOCK DONANTES - OBTENER PERFIL ===");
    System.out.println("Buscando perfil para usuarioId: [" + usuarioId + "]");
    return new DonanteProfileDTO("donante-123", usuarioId, "Juan Pérez", "juan.perez@example.com");
  }

  @Override
  public DonanteDTO crearDonanteHumano(String usuarioId, DonanteHumanoCreateDTO dto) {
    String donanteId = UUID.randomUUID().toString();
    return new DonanteDTO(donanteId, "humana", dto.nombre(), dto.tipoDocumento(), dto.documento(), dto.email());
  }

  @Override
  public DonanteDTO crearDonanteJuridico(String usuarioId, DonanteJuridicoCreateDTO dto) {
    String donanteId = UUID.randomUUID().toString();
    return new DonanteDTO(donanteId, "juridica", dto.razonSocial(), dto.tipoDocumento(), dto.documento(), dto.email());
  }
}
