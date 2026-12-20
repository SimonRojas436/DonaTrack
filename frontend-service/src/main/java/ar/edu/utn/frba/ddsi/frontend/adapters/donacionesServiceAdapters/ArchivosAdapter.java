package ar.edu.utn.frba.ddsi.frontend.adapters.donacionesServiceAdapters;

import ar.edu.utn.frba.ddsi.frontend.dtos.archivos.ArchivoSubidoDTO;
import org.springframework.web.multipart.MultipartFile;

public interface ArchivosAdapter {

  ArchivoSubidoDTO subirFoto(MultipartFile foto, String tipo);
}
