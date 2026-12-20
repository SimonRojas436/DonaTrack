package ar.edu.utn.frba.ddsi.donaciones.entities.importaciones.lectores;

import ar.edu.utn.frba.ddsi.donaciones.dtos.importaciones.DonanteImportCreateRequest;
import java.io.InputStream;
import java.util.List;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

@Component
public class LectorArchivo {
  private final List<EstrategiaLectura> estrategias;

  public LectorArchivo(List<EstrategiaLectura> estrategias) {
    Assert.notEmpty(estrategias, "La lista de estrategias de lectura no puede ser nula ni estar vacía");
    this.estrategias = estrategias;
  }

  public List<DonanteImportCreateRequest> importarUsando(String nombreArchivo, InputStream inputStream) {
    Assert.hasText(nombreArchivo, "El nombre del archivo no puede estar vacío");
    Assert.notNull(inputStream, "El InputStream no puede ser nulo");

    EstrategiaLectura estrategia = estrategias.stream()
        .filter(e -> e.soporta(nombreArchivo))
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("No existe estrategia para el archivo: " + nombreArchivo));

    return estrategia.importarArchivo(inputStream);
  }
}
