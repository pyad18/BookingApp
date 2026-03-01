package com.xyz.moviebooker.shared;

import java.math.BigDecimal; import java.time.Instant; import java.util.UUID; public record ShowDto(UUID id, UUID screenId, UUID movieId, Instant startTime, BigDecimal basePrice, String status){}
