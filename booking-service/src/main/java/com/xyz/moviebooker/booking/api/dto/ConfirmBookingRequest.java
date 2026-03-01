package com.xyz.moviebooker.booking.api.dto;

import jakarta.validation.constraints.*; import java.util.UUID; public record ConfirmBookingRequest(@NotNull UUID holdId,@NotBlank String paymentMethod){}
