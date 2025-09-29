package com.example.cheethakademy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    @GetMapping("/api/v1/payments")
    public String helloPayment() {
        return "Hola mundo desde Payments!";
    }
}
