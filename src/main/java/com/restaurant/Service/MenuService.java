package com.restaurant.Service;

import com.restaurant.Dto.*;
import com.restaurant.Entity.MenuItem;
import com.restaurant.GlobalException.ResourceNotFoundException;
import com.restaurant.Repository.MenuItemRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {

    private final MenuItemRepository menuRepository;

    public MenuService(MenuItemRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public List<MenuItemResponseDto> getAvailableItems() {

        return menuRepository.findByAvailableTrue()
                .stream()
                .map(item -> new MenuItemResponseDto(
                        item.getId(),
                        item.getName(),
                        item.getCategory(),
                        item.getPrice(),
                        item.isAvailable()
                ))
                .toList();
    }

    public MenuItemResponseDto addMenuItem(
            MenuItemRequestDto request) {

        MenuItem item = new MenuItem();

        item.setName(request.name());
        item.setCategory(request.category());
        item.setPrice(request.price());
        item.setAvailable(request.available());

        MenuItem saved = menuRepository.save(item);

        return new MenuItemResponseDto(
                saved.getId(),
                saved.getName(),
                saved.getCategory(),
                saved.getPrice(),
                saved.isAvailable()
        );
    }
}