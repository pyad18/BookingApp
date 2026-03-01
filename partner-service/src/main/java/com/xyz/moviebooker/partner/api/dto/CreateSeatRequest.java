package com.xyz.moviebooker.partner.api.dto;

import jakarta.validation.constraints.*; import java.util.UUID; public record CreateSeatRequest(@NotNull UUID screenId,@NotBlank String rowLabel,@Min(1) int seatNumber,@NotBlank String seatType){}
