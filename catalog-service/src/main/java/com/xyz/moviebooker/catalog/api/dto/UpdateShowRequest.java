package com.xyz.moviebooker.catalog.api.dto;

import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.time.Instant; public record UpdateShowRequest(@NotNull Instant startTime,@NotNull BigDecimal basePrice,@NotBlank String status){}
