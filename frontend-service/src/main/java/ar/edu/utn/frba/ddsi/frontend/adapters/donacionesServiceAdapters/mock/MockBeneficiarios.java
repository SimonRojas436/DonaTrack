package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.BeneficiariosAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioCreateDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioPageDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.beneficiarios.BeneficiarioProfileDTO;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class MockBeneficiarios implements BeneficiariosAdapter {
  private final List<BeneficiarioDTO> mockBeneficiarios = List.of(
      new BeneficiarioDTO(
          "b1",
          "Escuela Rural Nº10",
          "Ruta Provincial 41 Km 12, Mercedes",
          -34.6511, -59.4308,
          "Brindamos educación primaria y asistencia alimentaria diaria a más de 120 niños y niñas de zonas rurales.",
          "https://images.unsplash.com/photo-1580582932707-520aed937b7b?auto=format&fit=crop&w=600&q=80"
      ),
      new BeneficiarioDTO(
          "b2",
          "Comedor Infantil Los Piletones",
          "Plumerillo 3995, Villa Soldati, CABA",
          -34.6685, -58.4412,
          "Asistencia alimentaria integral y apoyo escolar para familias en situación de vulnerabilidad social.",
          "https://images.unsplash.com/photo-1488521787991-ed7bbaae773c?auto=format&fit=crop&w=600&q=80"
      ),
      new BeneficiarioDTO(
          "b3",
          "Hogar de Tránsito San José",
          "Av. Rivadavia 8720, Floresta, CABA",
          -34.6321, -58.4811,
          "Alojamiento temporal, ropa y talleres de oficio para personas mayores en situación de calle.",
          "https://images.unsplash.com/photo-1532629345422-7515f3d16bb0?auto=format&fit=crop&w=600&q=80"
      ),
      new BeneficiarioDTO(
          "b4",
          "Centro Comunitario Sol Naciente",
          "Calle 14 n° 850, Berazategui",
          -34.7633, -58.2119,
          "Espacio de contención barrial con ropero comunitario y apoyo pedagógico para adolescentes.",
          "https://images.unsplash.com/photo-1509099836639-18ba1795216d?auto=format&fit=crop&w=600&q=80"
      )
  );

  @Override
  public BeneficiarioPageDTO obtenerBeneficiarios(int page, int size) {
    // Simula respuesta paginada con los datos mock
    int totalElements = mockBeneficiarios.size();
    int totalPages = (int) Math.ceil((double) totalElements / size);

    return new BeneficiarioPageDTO(
        mockBeneficiarios,
        page,
        size,
        totalElements,
        totalPages,
        page == 0,
        page >= totalPages - 1
    );
  }

  @Override
  public BeneficiarioDTO obtenerBeneficiarioPorId(String id) {
    return mockBeneficiarios.stream()
        .filter(b -> b.id().equals(id))
        .findFirst()
        .orElse(mockBeneficiarios.get(0));
  }

  @Override
  public BeneficiarioProfileDTO obtenerPerfilBeneficiario(String usuarioId) {
    System.out.println("=== EJECUTANDO MOCK BENEFICIARIOS - OBTENER PERFIL ===");
    System.out.println("Buscando perfil para usuarioId: [" + usuarioId + "]");
    return new BeneficiarioProfileDTO("b1", usuarioId, "Escuela Rural Nº10", "Ruta Provincial 41 Km 12, Mercedes");
  }

  @Override
  public BeneficiarioDTO crearBeneficiario(String usuarioId, BeneficiarioCreateDTO beneficiarioDTO) {
    return null;
  }
}
