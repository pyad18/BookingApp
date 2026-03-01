package com.xyz.moviebooker.notification.messaging;

import com.xyz.moviebooker.shared.events.BookingCancelledEvent;
import com.xyz.moviebooker.notification.domain.Notification;
import com.xyz.moviebooker.notification.repo.NotificationRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class BookingCancelledListener {
  private final NotificationRepository repo;

  public BookingCancelledListener(NotificationRepository repo) {
    this.repo = repo;
  }

  @KafkaListener(topics = "${topics.bookingCancelled:booking.cancelled}", groupId = "notification-service")
  public void onBookingCancelled(BookingCancelledEvent ev) {
    var n = new Notification(
        UUID.randomUUID(),
        ev.userId(),
        "EMAIL",
        "Booking Cancelled",
        "Your booking " + ev.bookingId() + " has been cancelled.",
        ev.bookingId().toString(),
        Instant.now()
    );
    repo.save(n);
  }
}
