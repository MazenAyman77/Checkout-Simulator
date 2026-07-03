package com.mazenscode.checkout.controller;

import com.mazenscode.checkout.dto.CreateOrderRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("order", new CreateOrderRequest());

        return "order";
    }

}
