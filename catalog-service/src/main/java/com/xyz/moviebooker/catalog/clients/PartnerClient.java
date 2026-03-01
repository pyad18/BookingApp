package com.xyz.moviebooker.catalog.clients;

import com.xyz.moviebooker.shared.TheatreDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient.Builder;
import java.util.UUID;

@Component
public class PartnerClient {
  private final WebClient webClient;
  public PartnerClient(Builder webClientBuilder, @Value("${app.clients.partnerBaseUrl}") String baseUrl) {
    this.webClient = webClientBuilder.baseUrl(baseUrl)
      .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer demo-internal-token").build();
  }
  public TheatreDto screenMeta(UUID screenId) {
    return webClient.get().uri("/api/internal/screens/<built-in function id>", screenId).retrieve().bodyToMono(TheatreDto.class).block();
  }
}
