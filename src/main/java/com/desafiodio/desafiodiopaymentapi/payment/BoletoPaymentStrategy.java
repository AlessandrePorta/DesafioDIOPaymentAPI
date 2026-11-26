package com.desafiodio.desafiodiopaymentapi.payment;

import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
class BoletoPaymentStrategy implements PaymentStrategy {
    @Override
    public PaymentMethod method() {
        return PaymentMethod.BOLETO;
    }

    @Override
    public Result simulate(UUID paymentId) {
        return new Result(PaymentStatus.PENDING, "Boleto simulado. Referência: BOLETO-" + paymentId);
    }
}
