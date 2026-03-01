package com.xyz.moviebooker.booking.messaging;

import com.xyz.moviebooker.shared.events.BookingConfirmedEvent;
import com.xyz.moviebooker.shared.events.BookingCancelledEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class BookingEventPublisher {
  private final KafkaTemplate<String, Object> kafka;
  private final String bookingConfirmedTopic;
  private final String bookingCancelledTopic;

  public BookingEventPublisher(KafkaTemplate<String, Object> kafka, String bookingConfirmedTopic, String bookingCancelledTopic) {
    this.kafka = kafka;
    this.bookingConfirmedTopic = bookingConfirmedTopic;
    this.bookingCancelledTopic = bookingCancelledTopic;
  }

  public void publishBookingConfirmed(BookingConfirmedEvent event) {
    // key by bookingId for ordering per booking
    kafka.send(bookingConfirmedTopic, event.bookingId().toString(), event);
  }


  public void publishBookingCancelled(BookingCancelledEvent event) {
    kafka.send(bookingCancelledTopic, event.bookingId().toString(), event);
  }
}
