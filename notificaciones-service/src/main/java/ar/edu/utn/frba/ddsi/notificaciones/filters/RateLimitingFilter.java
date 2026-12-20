package ar.edu.utn.frba.ddsi.notificaciones.filters;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class RateLimitingFilter extends OncePerRequestFilter {

  private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();

  @Value("${rate-limiting.capacity:60}")
  private int capacity;

  @Value("${rate-limiting.duration-minutes:1}")
  private int durationMinutes;

  private Bucket createNewBucket() {
    Bandwidth limit = Bandwidth.classic(
        capacity,
        Refill.intervally(capacity, Duration.ofMinutes(durationMinutes))
    );
    return Bucket.builder()
        .addLimit(limit)
        .build();
  }

  @Override
  protected void doFilterInternal(HttpServletRequest request,
                                  HttpServletResponse response,
                                  FilterChain filterChain) throws ServletException, IOException {

    String path = request.getRequestURI();

    if (path.startsWith("/actuator")) {
      filterChain.doFilter(request, response);
      return;
    }

    String clientIp = getClientIP(request);
    Bucket bucket = buckets.computeIfAbsent(clientIp, k -> createNewBucket());

    if (bucket.tryConsume(1)) {
      filterChain.doFilter(request, response);
    } else {
      response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
      response.setContentType("application/json");
      response.getWriter().write("{\"error\": \"Too Many Requests\", \"message\": \"Has superado el limite de " + capacity + " peticiones cada " + durationMinutes + " minuto(s).\"}");
    }
  }

  private String getClientIP(HttpServletRequest request) {
    String xfHeader = request.getHeader("X-Forwarded-For");
    if (xfHeader == null || xfHeader.isEmpty()) {
      return request.getRemoteAddr();
    }
    return xfHeader.split(",")[0];
  }
}
