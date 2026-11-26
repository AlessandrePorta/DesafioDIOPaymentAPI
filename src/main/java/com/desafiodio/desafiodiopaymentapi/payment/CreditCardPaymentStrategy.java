package com.desafiodio.desafiodiopaymentapi.payment;

import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
class CreditCardPaymentStrategy implements PaymentStrategy {
    @Override
    public PaymentMethod method() {
        return PaymentMethod.CREDIT_CARD;
    }

    @Override
    public Result simulate(UUID paymentId) {
        return new Result(PaymentStatus.APPROVED, "Autorização simulada: CARD-" + paymentId);
    }
}
