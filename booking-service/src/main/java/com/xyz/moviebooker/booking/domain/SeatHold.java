package com.xyz.moviebooker.booking.domain;

import java.time.Instant; import java.util.List; import java.util.UUID;
public record SeatHold(UUID holdId, String userId, UUID showId, UUID screenId, List<UUID> seatIds, Instant createdAt) {}
