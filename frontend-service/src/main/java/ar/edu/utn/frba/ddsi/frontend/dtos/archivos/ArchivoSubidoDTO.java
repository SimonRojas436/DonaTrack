package ar.edu.utn.frba.ddsi.frontend.dtos.archivos;

public record ArchivoSubidoDTO(
    String url,
    String nombreArchivo,
    String contentType,
    long tamanioBytes
) {}
