package com.restaurant.Service;

import com.restaurant.Dto.*;
import com.restaurant.Entity.*;
import com.restaurant.GlobalException.ResourceNotFoundException;
import com.restaurant.Repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final MenuItemRepository menuRepository;

    public OrderService(
            OrderRepository orderRepository,
            MenuItemRepository menuRepository) {

        this.orderRepository = orderRepository;
        this.menuRepository = menuRepository;
    }

    @Transactional
    public OrderResponseDto placeOrder(
            CreateOrderRequestDto request) {

        Order order = new Order();

        order.setCreatedAt(LocalDateTime.now());
        order.setStatus("PLACED");

        for (OrderItemRequestDto requestItem : request.items()) {

            MenuItem menuItem = menuRepository
                    .findById(requestItem.menuItemId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Menu item not found: "
                                            + requestItem.menuItemId()
                            ));

            if (!menuItem.isAvailable()) {
                throw new IllegalArgumentException(
                        "Menu item is unavailable: "
                                + menuItem.getName()
                );
            }

            OrderItem orderItem = new OrderItem();

            orderItem.setOrder(order);
            orderItem.setMenuItem(menuItem);
            orderItem.setQuantity(requestItem.quantity());
            orderItem.setPrice(menuItem.getPrice());

            order.getOrderItems().add(orderItem);
        }

        Order savedOrder = orderRepository.save(order);

        return convertToResponse(savedOrder);
    }

    @Transactional(readOnly = true)
    public OrderResponseDto getOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found: " + id
                        ));

        return convertToResponse(order);
    }

    private OrderResponseDto convertToResponse(Order order) {

        List<OrderItemResponseDto> items =
                order.getOrderItems()
                        .stream()
                        .map(item -> new OrderItemResponseDto(
                                item.getMenuItem().getId(),
                                item.getMenuItem().getName(),
                                item.getQuantity(),
                                item.getPrice(),
                                item.getPrice() * item.getQuantity()
                        ))
                        .toList();

        double total = items.stream()
                .mapToDouble(OrderItemResponseDto::subtotal)
                .sum();

        return new OrderResponseDto(
                order.getId(),
                order.getCreatedAt(),
                order.getStatus(),
                items,
                total
        );
    }
}