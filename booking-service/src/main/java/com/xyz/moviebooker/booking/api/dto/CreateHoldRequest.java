package com.xyz.moviebooker.booking.api.dto;

import jakarta.validation.constraints.*; import java.util.*; public record CreateHoldRequest(@NotNull UUID showId,@NotNull UUID screenId,@NotNull List<UUID> seatIds){}
