package ar.edu.utn.frba.ddsi.frontend.services;

import ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters.ArchivosAdapter;
import ar.edu.utn.frba.ddsi.frontend.dtos.archivos.ArchivoSubidoDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ArchivosService {
  private final ArchivosAdapter archivosAdapter;

  public ArchivosService(
      ArchivosAdapter archivosAdapter
  ) {
    this.archivosAdapter = archivosAdapter;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public ArchivoSubidoDTO subirFoto(MultipartFile foto, String tipo) {
    return archivosAdapter.subirFoto(foto, tipo);
  }
}
