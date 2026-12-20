package ar.edu.utn.frba.ddsi.donaciones.entities.importaciones.lectores;

import ar.edu.utn.frba.ddsi.donaciones.dtos.importaciones.DonanteImportCreateRequest;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoDocumento;
import ar.edu.utn.frba.ddsi.donaciones.entities.donantes.TipoPersona;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class EstrategiaCSV implements EstrategiaLectura {

  @Override
  public boolean soporta(String nombreArchivo) {
    return nombreArchivo != null && nombreArchivo.toLowerCase().endsWith(".csv");
  }

  @Override
  public List<DonanteImportCreateRequest> importarArchivo(InputStream inputStream) {
    if (inputStream == null) { throw new IllegalArgumentException("El archivo no puede ser null"); }

    try {
      byte[] bytes = inputStream.readAllBytes();
      
      try {
        return importarConEncoding(new ByteArrayInputStream(bytes), StandardCharsets.UTF_8);
      } catch (Exception e) {
        return importarConEncoding(new ByteArrayInputStream(bytes), Charset.forName("Windows-1252"));
      }
    } catch (Exception e) {
      throw new RuntimeException("Error procesando el archivo", e);
    }
  }

  private List<DonanteImportCreateRequest> importarConEncoding(InputStream inputStream, Charset charset) throws Exception {
    List<DonanteImportCreateRequest> donantes = new ArrayList<>();

    try (BufferedReader bf = new BufferedReader(new InputStreamReader(inputStream, charset))) {
      String linea;
      bf.readLine();

      while((linea = bf.readLine()) != null) {
        if (!linea.isBlank()) {
          if (linea.contains("�")) {
            throw new IllegalArgumentException("Caracteres corruptos detectados, se requiere otro encoding");
          }
          donantes.add(mapearLineaADonante(linea));
        }
      }
    }

    return donantes;
  }

  private DonanteImportCreateRequest mapearLineaADonante(String linea) {
    String[] campos = linea.split(",");
    if (campos.length < 6) {
      throw new IllegalArgumentException("Línea malformada en el CSV. Se esperaban 6 campos");
    }

    return new DonanteImportCreateRequest(
        TipoPersona.valueOf(campos[0].replace("\"", "").trim().toUpperCase()),
        TipoDocumento.valueOf(campos[1].replace("\"", "").trim().toUpperCase()),
        campos[2].replace("\"", "").trim(),
        campos[3].replace("\"", "").trim(),
        campos[4].replace("\"", "").trim(),
        campos[5].replace("\"", "").trim()
    );
  }
}
