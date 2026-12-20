package ar.edu.utn.frba.ddsi.donaciones.adapters.impl;

import ar.edu.utn.frba.ddsi.donaciones.adapters.FileStorageAdapter;
import java.io.InputStream;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Component
public class BackblazeFileStorage implements FileStorageAdapter {
  private final S3Client s3Client;
  private final String bucketName;
  private final String endpoint;

  public BackblazeFileStorage(
      S3Client s3Client,
      @Value("${storage.bucket}") String bucket,
      @Value("${storage.endpoint}") String endpoint
  ) {
    this.s3Client = s3Client;
    this.bucketName = bucket;
    this.endpoint = endpoint;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  @Override
  public void subirArchivo(String path, InputStream inputStream, long contentLength, String contentType) {
    PutObjectRequest request = PutObjectRequest.builder()
        .bucket(bucketName)
        .key(path)
        .contentType(contentType)
        .build();
    s3Client.putObject(request, RequestBody.fromInputStream(inputStream, contentLength));
  }

  @Override
  public InputStream descargarArchivo(String path) {
    GetObjectRequest request = GetObjectRequest.builder()
        .bucket(bucketName)
        .key(path)
        .build();
    return s3Client.getObject(request);
  }
}
