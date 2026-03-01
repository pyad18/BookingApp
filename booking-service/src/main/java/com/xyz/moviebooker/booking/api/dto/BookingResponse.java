package com.xyz.moviebooker.booking.api.dto;

import java.math.BigDecimal; import java.util.*; public record BookingResponse(UUID bookingId, UUID showId, List<UUID> seatIds, BigDecimal baseAmount, BigDecimal discountAmount, BigDecimal finalAmount, String paymentRef, String status){}
