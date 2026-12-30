package com.restaurant.Dto;

import java.time.LocalDateTime;
import java.util.List;

public record OrderResponseDto(
        Long id,
        LocalDateTime createdAt,
        String status,
        List<OrderItemResponseDto> items,
        double total
) {}