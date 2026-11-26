package com.desafiodio.desafiodiopaymentapi.payment;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;

import static java.util.stream.Collectors.toUnmodifiableMap;

@Service
class PaymentFacade {
    private final PaymentRepository repository;
    private final Map<PaymentMethod, PaymentStrategy> strategies;

    PaymentFacade(PaymentRepository repository, List<PaymentStrategy> strategies) {
        this.repository = repository;
        this.strategies = strategies.stream()
                .collect(toUnmodifiableMap(PaymentStrategy::method, Function.identity()));
        if (this.strategies.size() != PaymentMethod.values().length) {
            throw new IllegalStateException("Cada método de pagamento precisa de uma estratégia");
        }
    }

    @Transactional
    public PaymentResponse create(PaymentRequest request) {
        UUID id = UUID.randomUUID();
        PaymentStrategy.Result result = strategies.get(request.method()).simulate(id);
        Instant createdAt = Instant.now().truncatedTo(ChronoUnit.MICROS);
        return repository.save(new Payment(id, request, result, createdAt)).toResponse();
    }

    @Transactional(readOnly = true)
    public Optional<PaymentResponse> find(UUID id) {
        return repository.findById(id).map(Payment::toResponse);
    }
}
