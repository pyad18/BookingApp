package com.xyz.moviebooker.shared;

import java.util.UUID; public record TheatreDto(UUID theatreId, String theatreName, String city, String address, UUID screenId, String screenName){}
