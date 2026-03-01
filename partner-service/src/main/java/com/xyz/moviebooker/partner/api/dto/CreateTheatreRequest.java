package com.xyz.moviebooker.partner.api.dto;

import jakarta.validation.constraints.*; public record CreateTheatreRequest(@NotBlank String name,@NotBlank String city,@NotBlank String address){}
