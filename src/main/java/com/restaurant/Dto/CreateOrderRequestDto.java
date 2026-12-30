package com.restaurant.Dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

public record CreateOrderRequestDto(

        @NotEmpty(message = "Order must contain items")
        List<@Valid OrderItemRequestDto> items
) {}