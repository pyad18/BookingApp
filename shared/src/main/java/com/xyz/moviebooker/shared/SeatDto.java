package com.xyz.moviebooker.shared;

import java.util.UUID; public record SeatDto(UUID id, UUID screenId, String rowLabel, int seatNumber, String seatType, boolean active){}
