package ar.edu.utn.frba.ddsi.donaciones.dtos.archivos;

public record ArchivoSubidoResponse(
    String url,
    String nombreArchivo,
    String contentType,
    long tamanioBytes
) {}
