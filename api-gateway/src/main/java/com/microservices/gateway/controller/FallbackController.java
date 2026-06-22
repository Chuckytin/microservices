package com.microservices.gateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/order")
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public Map<String, String> orderFallback() {
        return Map.of(
                "status", "503",
                "message", "Order Service is currently unavailable. Please try again later."
        );
    }

    @GetMapping("/inventory")
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public Map<String, String> inventoryFallback() {
        return Map.of(
                "status", "503",
                "message", "Inventory Service is currently unavailable. Please try again later."
        );
    }

    @GetMapping("/product")
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public Map<String, String> productFallback() {
        return Map.of(
                "status", "503",
                "message", "Product Service is currently unavailable. Please try again later."
        );
    }
}