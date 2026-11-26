package com.desafiodio.desafiodiopaymentapi.payment;

import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
class PixPaymentStrategy implements PaymentStrategy {
    @Override
    public PaymentMethod method() {
        return PaymentMethod.PIX;
    }

    @Override
    public Result simulate(UUID paymentId) {
        return new Result(PaymentStatus.PENDING, "Pix simulado. Referência: PIX-" + paymentId);
    }
}
