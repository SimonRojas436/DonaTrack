package ar.edu.utn.frba.ddsi.logistica.security;

import ar.edu.utn.frba.ddsi.logistica.exceptions.UnauthorizedException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DisilabSignatureValidator {
  private final String clientSecret;

  public DisilabSignatureValidator(
      @Value("${disilab.api.client-secret}") String clientSecret
  ) {
    this.clientSecret = clientSecret;
  }

  /*<---------------------------------------------------------------------------------------------------------------->*/

  public void validarFirma(String rawBody, String headerSignature) {
    if (headerSignature == null || !headerSignature.startsWith("sha256=")) {
      throw new UnauthorizedException("Firma ausente o malformada");
    }

    String hashRecibido = headerSignature.substring(7);
    String hashEsperado;

    try {
      Mac hmac = Mac.getInstance("HmacSHA256");
      SecretKeySpec secretKey = new SecretKeySpec(clientSecret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
      hmac.init(secretKey);

      byte[] hashBytes = hmac.doFinal(rawBody.getBytes(StandardCharsets.UTF_8));
      hashEsperado = HexFormat.of().formatHex(hashBytes);
    } catch (Exception e) {
      throw new IllegalArgumentException("Error al procesar la firma criptográfica", e);
    }

    if (!MessageDigest.isEqual(hashEsperado.getBytes(StandardCharsets.UTF_8), hashRecibido.getBytes(StandardCharsets.UTF_8))) {
      throw new UnauthorizedException("Firma inválida");
    }
  }
}
