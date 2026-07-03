package com.mazenscode.checkout.service;

import com.mazenscode.checkout.entity.Order;
import com.mazenscode.checkout.entity.Payment;
import com.mazenscode.checkout.entity.PaymentStatus;
import com.mazenscode.checkout.repo.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment createPayment(Order order) {

        Payment payment = Payment.builder()
                .order(order)
                .amount(order.getAmount())
                .currency(order.getCurrency())
                .paymentStatus(PaymentStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        return repository.save(payment);
    }

    public Payment save(Payment payment) {
        return repository.save(payment);
    }

    public Payment getPayment(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found"));
    }

}
