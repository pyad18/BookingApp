package com.xyz.moviebooker.booking.clients;

import com.xyz.moviebooker.shared.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient.Builder;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import java.util.List;
import java.util.UUID;

@Component
public class ServiceClients {
  private final WebClient partner;
  private final WebClient catalog;
  private final WebClient payment;
  private final WebClient user;
  private final WebClient notification;

  public ServiceClients(Builder webClientBuilder,
      @Value("${app.clients.partnerBaseUrl}") String partnerBase,
      @Value("${app.clients.catalogBaseUrl}") String catalogBase,
      @Value("${app.clients.paymentBaseUrl}") String paymentBase,
      @Value("${app.clients.userBaseUrl}") String userBase,
      @Value("${app.clients.notificationBaseUrl}") String notifBase) {
    this.partner = webClientBuilder.baseUrl(partnerBase).defaultHeader(HttpHeaders.AUTHORIZATION,"Bearer demo-internal-token").build();
    this.catalog = webClientBuilder.baseUrl(catalogBase).defaultHeader(HttpHeaders.AUTHORIZATION,"Bearer demo-internal-token").build();
    this.payment = webClientBuilder.baseUrl(paymentBase).defaultHeader(HttpHeaders.AUTHORIZATION,"Bearer demo-internal-token").build();
    this.user = webClientBuilder.baseUrl(userBase).defaultHeader(HttpHeaders.AUTHORIZATION,"Bearer demo-internal-token").build();
    this.notification = webClientBuilder.baseUrl(notifBase).defaultHeader(HttpHeaders.AUTHORIZATION,"Bearer demo-internal-token").build();
  }
  @CircuitBreaker(name = "partnerClient", fallbackMethod = "screenMetaFallback")

  public TheatreDto screenMeta(UUID screenId) {
    return partner.get().uri("/api/internal/screens/{id}", screenId).retrieve().bodyToMono(TheatreDto.class).block();
  }
  @CircuitBreaker(name = "partnerClient", fallbackMethod = "seatsFallback")
  public List<SeatDto> seats(UUID screenId) {
    return partner.get().uri(uriBuilder -> uriBuilder.path("/api/internal/screens/{id}/seats").queryParam("onlyActive", true).build(screenId))
        .retrieve().bodyToFlux(SeatDto.class).collectList().block();
  }
  @CircuitBreaker(name = "catalogClient", fallbackMethod = "showFallback")
  public ShowDto show(UUID showId) {
    // reuse catalog B2C /shows? not; create internal endpoint? We'll just call /api/b2c/shows and filter is heavy.
    // For demo: Booking stores showId only; pricing uses base price from hold request's show price? We'll require booking service to call catalog internal endpoint below.
    return catalog.get().uri("/api/internal/shows/{id}", showId).retrieve().bodyToMono(ShowDto.class).block();
  }
  @CircuitBreaker(name = "catalogClient", fallbackMethod = "blockedSeatsFallback")
  public List<UUID> blockedSeats(UUID showId) {
    return catalog.get().uri("/api/internal/shows/{id}/blocked-seats", showId).retrieve().bodyToFlux(UUID.class).collectList().block();
  }
  @CircuitBreaker(name = "paymentClient", fallbackMethod = "chargeFallback")
  public PaymentChargeResponse charge(PaymentChargeRequest req) {
    return payment.post().uri("/api/internal/charge").bodyValue(req).retrieve().bodyToMono(PaymentChargeResponse.class).block();
  }
  @CircuitBreaker(name = "userClient", fallbackMethod = "userFallback")
  public UserDto user(String userId) {
    return user.get().uri("/api/internal/users/{id}", userId).retrieve().bodyToMono(UserDto.class).block();
  }
  @CircuitBreaker(name = "notificationClient", fallbackMethod = "notifyFallback")
  public void notify(NotificationRequest req) {
    notification.post().uri("/api/internal/notify").bodyValue(req).retrieve().bodyToMono(Void.class).block();
  }
}
