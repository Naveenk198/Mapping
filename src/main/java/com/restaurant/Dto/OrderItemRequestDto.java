package com.restaurant.Dto;

import jakarta.validation.constraints.*;

public record OrderItemRequestDto(

        @NotNull(message = "Menu item ID is required")
        Long menuItemId,

        @Min(value = 1, message = "Quantity must be greater than zero")
        int quantity
) {}