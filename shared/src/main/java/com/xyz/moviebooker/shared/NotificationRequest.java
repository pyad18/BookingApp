package com.xyz.moviebooker.shared; public record NotificationRequest(String userId, String channel, String subject, String body, String correlationId){}
