package com.mazenscode.checkout.controller;

import com.mazenscode.checkout.dto.CheckoutRequest;
import com.mazenscode.checkout.entity.Order;
import com.mazenscode.checkout.service.CheckoutService;
import com.mazenscode.checkout.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    private final OrderService orderService;
    private final CheckoutService checkoutService;

    public CheckoutController(
            OrderService orderService,
            CheckoutService checkoutService) {

        this.orderService = orderService;
        this.checkoutService = checkoutService;
    }

    @GetMapping("/{id}")
    public String checkoutPage(
            @PathVariable Long id,
            Model model) {

        Order order = orderService.getOrder(id);

        model.addAttribute("order", order);
        model.addAttribute("checkout", new CheckoutRequest());

        return "checkout";
    }

    @PostMapping("/{id}")
    public String checkout(
            @PathVariable Long id,
            @Valid @ModelAttribute("checkout") CheckoutRequest request,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {

            model.addAttribute("order",
                    orderService.getOrder(id));

            return "checkout";
        }

        checkoutService.saveCheckout(id, request);

        return "redirect:/payment/start/" + id;
    }

}
