package com.desafiodio.desafiodiopaymentapi.payment;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
class Payment {
    @Id
    private UUID id;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod method;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    @Column(nullable = false)
    private String instructions;

    @Column(nullable = false)
    private Instant createdAt;

    protected Payment() {}

    Payment(UUID id, PaymentRequest request, PaymentStrategy.Result result, Instant createdAt) {
        this.id = id;
        this.amount = request.amount().setScale(2);
        this.method = request.method();
        this.status = result.status();
        this.instructions = result.instructions();
        this.createdAt = createdAt;
    }

    PaymentResponse toResponse() {
        return new PaymentResponse(id, amount, method, status, instructions, createdAt);
    }
}
