package com.restaurant.Dto;

import jakarta.validation.constraints.*;

public record MenuItemRequestDto(

        @NotBlank(message = "Name is required")
        String name,

        @NotBlank(message = "Category is required")
        String category,

        @Positive(message = "Price must be positive")
        double price,

        boolean available
) {}