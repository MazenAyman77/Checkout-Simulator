package com.mazenscode.checkout.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    @GetMapping("/start/{id}")
    public String startPayment(
            @PathVariable Long id) {

        return "redirect:/payment/success?id=" + id;
    }

    @GetMapping("/success")
    public String success() {
        return "success";
    }

    @GetMapping("/failure")
    public String failure() {
        return "failure";
    }

}
