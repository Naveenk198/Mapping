package com.restaurant.Dto;

public record OrderItemResponseDto(
        Long menuItemId,
        String name,
        int quantity,
        double price,
        double subtotal
) {}