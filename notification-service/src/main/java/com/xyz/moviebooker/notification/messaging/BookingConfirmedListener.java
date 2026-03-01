package com.xyz.moviebooker.notification.messaging;

import com.xyz.moviebooker.shared.events.BookingConfirmedEvent;
import com.xyz.moviebooker.notification.domain.Notification;
import com.xyz.moviebooker.notification.repo.NotificationRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class BookingConfirmedListener {
  private final NotificationRepository repo;

  public BookingConfirmedListener(NotificationRepository repo) {
    this.repo = repo;
  }

  @KafkaListener(topics = "${topics.bookingConfirmed:booking.confirmed}", groupId = "notification-service")
  public void onBookingConfirmed(BookingConfirmedEvent ev) {
    // In real system, we'd resolve channels, templates, preferences, etc.
    var n = new Notification(
        UUID.randomUUID(),
        ev.userId(),
        "EMAIL",
        "Booking Confirmed",
        "Your booking " + ev.bookingId() + " is confirmed. Amount: " + ev.finalAmount() + " " + ev.currency(),
        ev.bookingId().toString(),
        Instant.now()
    );
    repo.save(n);
  }
}
