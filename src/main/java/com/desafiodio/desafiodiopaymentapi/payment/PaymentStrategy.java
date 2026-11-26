package com.desafiodio.desafiodiopaymentapi.payment;

import java.util.UUID;

interface PaymentStrategy {
    PaymentMethod method();

    Result simulate(UUID paymentId);

    record Result(PaymentStatus status, String instructions) {}
}
