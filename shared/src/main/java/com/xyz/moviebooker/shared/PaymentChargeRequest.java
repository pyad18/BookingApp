package com.xyz.moviebooker.shared;

import java.math.BigDecimal; public record PaymentChargeRequest(String userId, BigDecimal amount, String currency, String method, String idempotencyKey){}
