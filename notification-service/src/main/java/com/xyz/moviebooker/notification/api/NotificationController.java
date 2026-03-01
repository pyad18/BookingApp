package com.xyz.moviebooker.notification.api;

import com.xyz.moviebooker.shared.NotificationRequest;
import com.xyz.moviebooker.notification.domain.Notification;
import com.xyz.moviebooker.notification.repo.NotificationRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.UUID;

@RestController @RequestMapping("/api") @Tag(name="Notification Service")
public class NotificationController {
  private final NotificationRepository repo;
  public NotificationController(NotificationRepository repo){this.repo=repo;}

  @PostMapping("/internal/notify") @PreAuthorize("hasRole('INTERNAL')")
  public void notify(@Valid @RequestBody NotificationRequest req) {
    repo.save(new Notification(UUID.randomUUID(), req.userId(), req.channel(), req.subject(), req.body(), req.correlationId(), Instant.now()));
  }
}
