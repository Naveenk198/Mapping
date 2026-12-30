package com.restaurant.Controller;

import com.restaurant.Dto.*;
import com.restaurant.Service.MenuService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/getallmenu")
    public List<MenuItemResponseDto> getMenu() {
        return menuService.getAvailableItems();
    }

    @PostMapping("/addmenu")
    public MenuItemResponseDto addMenuItem(
            @Valid @RequestBody MenuItemRequestDto request) {

        return menuService.addMenuItem(request);
    }
}