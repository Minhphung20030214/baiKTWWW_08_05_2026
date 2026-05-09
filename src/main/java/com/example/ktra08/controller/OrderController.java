package com.example.ktra08.controller;

import com.example.ktra08.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/buy/{bookId}")
    public String buy(@PathVariable Long bookId,
                      @RequestParam int quantity,
                      Authentication authentication,
                      Model model) {
        var order = orderService.buyBook(bookId, quantity, authentication.getName());
        model.addAttribute("order", order);
        return "payment-success";
    }
}
