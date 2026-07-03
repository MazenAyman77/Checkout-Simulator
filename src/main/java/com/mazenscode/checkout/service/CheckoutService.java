package com.mazenscode.checkout.service;

import com.mazenscode.checkout.dto.CheckoutRequest;
import com.mazenscode.checkout.entity.BillingShipping;
import com.mazenscode.checkout.entity.Order;
import com.mazenscode.checkout.entity.OrderStatus;
import com.mazenscode.checkout.repo.BillingShippingRepository;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private final BillingShippingRepository repository;

    private final OrderService orderService;

    public CheckoutService( BillingShippingRepository repository, OrderService orderService) {

        this.repository = repository;
        this.orderService = orderService;
    }

    public BillingShipping saveCheckout( Long orderId, CheckoutRequest request) {

        Order order = orderService.getOrder(orderId);

        BillingShipping checkout = BillingShipping.builder()
                .billingName(request.getBillingName())
                .billingEmail(request.getBillingEmail())
                .billingPhone(request.getBillingPhone())
                .billingAddress(request.getBillingAddress())
                .shippingName(request.getShippingName())
                .shippingPhone(request.getShippingPhone())
                .shippingAddress(request.getShippingAddress())
                .deliveryMethod("Shipping")
                .order(order)
                .build();

        repository.save(checkout);

        order.setStatus(OrderStatus.PENDING_PAYMENT);

        orderService.save(order);

        return checkout;
    }

}
