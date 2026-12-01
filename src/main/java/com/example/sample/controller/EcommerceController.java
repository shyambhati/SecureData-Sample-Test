package com.example.sample.controller;

import com.example.sample.model.Order;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ecommerce")
public class EcommerceController {

    @GetMapping("/orders/latest")
    public Order getLatestOrder() {
        return new Order(
                "ORD-1001",
                "Wireless Headphones",
                2999.00,
                "buyer@shopmail.com",
                "+91-9876543210",
                "4111111111119999"
        );
    }

    @PostMapping("/checkout")
    public Order checkout(@RequestBody Order order) {
        return order;
    }
}
