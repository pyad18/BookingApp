package com.xyz.moviebooker.catalog.api.dto;

import jakarta.validation.constraints.*; import java.util.*; public record InventoryRequest(@NotNull List<UUID> blockedSeatIds){}
