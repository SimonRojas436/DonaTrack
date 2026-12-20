package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.ImportacionesAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.importaciones.ImportacionDTO;
import ar.edu.utn.frba.ddsi.frontend.dtos.importaciones.ImportacionPageDTO;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
@Profile("mock")
public class MockImportaciones implements ImportacionesAdapter {
  private final List<ImportacionDTO> mockImportaciones = new ArrayList<>(List.of(
      new ImportacionDTO("imp-1", "donantes_septiembre.csv", "/uploads/donantes_septiembre.csv", true, LocalDateTime.now().minusDays(2), LocalDateTime.now().minusDays(2)),
      new ImportacionDTO("imp-2", "donaciones_escobar.csv", "/uploads/donaciones_escobar.csv", false, LocalDateTime.now().minusHours(3), null),
      new ImportacionDTO("imp-3", "necesidades_campana.csv", "/uploads/necesidades_campana.csv", true, LocalDateTime.now().minusDays(5), LocalDateTime.now().minusDays(5))
  ));

  @Override
  public ImportacionDTO subirArchivo(MultipartFile archivo) {
    String nombre = (archivo != null && !archivo.isEmpty()) ? archivo.getOriginalFilename() : "archivo_cargado.csv";
    ImportacionDTO nueva = new ImportacionDTO(
        UUID.randomUUID().toString(),
        nombre,
        "/uploads/" + nombre,
        false,
        LocalDateTime.now(),
        null
    );
    mockImportaciones.addFirst(nueva);
    return nueva;
  }

  @Override
  public void procesarPendiente(String id) {
    for (int i = 0; i < mockImportaciones.size(); i++) {
      ImportacionDTO imp = mockImportaciones.get(i);
      if (imp.id().equals(id)) {
        mockImportaciones.set(i, new ImportacionDTO(
            imp.id(), imp.nombreArchivo(), imp.rutaArchivo(), true, imp.fechaCreacion(), LocalDateTime.now()
        ));
        break;
      }
    }
  }

  @Override
  public ImportacionPageDTO obtenerImportaciones(int page, int size) {
    int total = mockImportaciones.size();
    int totalPages = (int) Math.ceil((double) total / (size > 0 ? size : 1));
    return new ImportacionPageDTO(mockImportaciones, page, size, total, totalPages, page == 0, page >= totalPages - 1);
  }
}
