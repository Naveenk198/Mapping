package com.restaurant.Dto;

public record MenuItemResponseDto(
        Long id,
        String name,
        String category,
        double price,
        boolean available
) {}