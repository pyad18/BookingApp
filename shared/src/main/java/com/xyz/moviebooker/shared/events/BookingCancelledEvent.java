package com.xyz.moviebooker.shared.events;

import java.time.Instant;
import java.util.UUID;

/** Event published when a booking is cancelled. */
public record BookingCancelledEvent(
    UUID bookingId,
    String userId,
    UUID showId,
    String reason,
    Instant createdAt
) {}
