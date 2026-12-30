package com.restaurant.Controller;

import com.restaurant.Dto.*;
import com.restaurant.Service.OrderService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/neworder")
    public OrderResponseDto placeOrder(
            @Valid @RequestBody CreateOrderRequestDto request) {

        return orderService.placeOrder(request);
    }

    @GetMapping("/{id}")
    public OrderResponseDto getOrder(@PathVariable Long id) {
        return orderService.getOrder(id);
    }
}