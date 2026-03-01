package com.xyz.moviebooker.booking.api.dto;

import jakarta.validation.constraints.*; import java.util.*; public record BulkCancelRequest(@NotNull List<UUID> bookingIds){}
