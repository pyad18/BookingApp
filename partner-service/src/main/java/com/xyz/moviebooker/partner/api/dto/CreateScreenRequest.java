package com.xyz.moviebooker.partner.api.dto;

import jakarta.validation.constraints.*; import java.util.UUID; public record CreateScreenRequest(@NotNull UUID theatreId,@NotBlank String name){}
