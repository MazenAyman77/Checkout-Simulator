package com.mazenscode.checkout.service;

import com.mazenscode.checkout.dto.CreateOrderRequest;
import com.mazenscode.checkout.entity.Order;
import com.mazenscode.checkout.entity.OrderStatus;
import com.mazenscode.checkout.repo.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order createOrder(CreateOrderRequest request) {

        Order order = Order.builder()
                .description(request.getDescription())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .status(OrderStatus.CREATED)
                .createdAt(LocalDateTime.now())
                .build();

        return repository.save(order);
    }

    public Order getOrder(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    public Order save(Order order) {
        return repository.save(order);
    }

}
