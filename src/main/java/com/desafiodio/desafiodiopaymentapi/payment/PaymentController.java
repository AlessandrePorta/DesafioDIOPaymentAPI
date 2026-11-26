package com.desafiodio.desafiodiopaymentapi.payment;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/payments")
class PaymentController {
    private final PaymentFacade facade;

    PaymentController(PaymentFacade facade) {
        this.facade = facade;
    }

    @PostMapping
    ResponseEntity<PaymentResponse> create(@Valid @RequestBody PaymentRequest request) {
        PaymentResponse payment = facade.create(request);
        return ResponseEntity.created(URI.create("/payments/" + payment.id())).body(payment);
    }

    @GetMapping("/{id}")
    ResponseEntity<PaymentResponse> find(@PathVariable UUID id) {
        return ResponseEntity.of(facade.find(id));
    }
}
