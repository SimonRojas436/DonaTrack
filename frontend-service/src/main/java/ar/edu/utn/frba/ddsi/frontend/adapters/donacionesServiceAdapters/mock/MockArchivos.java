package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.mock;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.ArchivosAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.archivos.ArchivoSubidoDTO;
import java.util.UUID;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
@Profile("mock")
public class MockArchivos implements ArchivosAdapter {

  @Override
  public ArchivoSubidoDTO subirFoto(MultipartFile foto, String tipo) {
    String mockUrl = "/servicio-donaciones/archivos/ver/" + tipo + "/" + UUID.randomUUID() + ".jpg";
    return new ArchivoSubidoDTO(
        mockUrl,
        foto != null ? foto.getOriginalFilename() : "comprobante-mock.jpg",
        "image/jpeg",
        1024L
    );
  }
}