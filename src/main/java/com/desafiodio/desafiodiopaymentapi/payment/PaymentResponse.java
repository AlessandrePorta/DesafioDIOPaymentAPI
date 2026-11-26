package com.desafiodio.desafiodiopaymentapi.payment;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record PaymentResponse(
        UUID id,
        BigDecimal amount,
        PaymentMethod method,
        PaymentStatus status,
        String instructions,
        Instant createdAt
) {}
