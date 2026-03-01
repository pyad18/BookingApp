package com.xyz.moviebooker.shared.events;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Event published by booking-service after successful booking confirmation.
 */
public record BookingConfirmedEvent(
    UUID bookingId,
    String userId,
    UUID showId,
    UUID screenId,
    List<UUID> seatIds,
    String currency,
    BigDecimal baseAmount,
    BigDecimal discount,
    BigDecimal finalAmount,
    String paymentRef,
    Instant createdAt
) {}
