package com.xyz.moviebooker.catalog.api.dto;

import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.time.Instant; import java.util.UUID; public record CreateShowRequest(@NotNull UUID screenId,@NotNull UUID movieId,@NotNull Instant startTime,@NotNull BigDecimal basePrice){}
