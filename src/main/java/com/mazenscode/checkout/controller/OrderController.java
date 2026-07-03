package com.mazenscode.checkout.controller;

import com.mazenscode.checkout.dto.CreateOrderRequest;
import com.mazenscode.checkout.entity.Order;
import com.mazenscode.checkout.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public String createOrder(
            @Valid @ModelAttribute("order") CreateOrderRequest request,
            BindingResult result) {

        if (result.hasErrors()) {
            return "order";
        }

        Order order = service.createOrder(request);

        return "redirect:/checkout/" + order.getId();
    }

}
