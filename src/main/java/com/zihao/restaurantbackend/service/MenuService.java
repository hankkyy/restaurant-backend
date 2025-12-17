package com.zihao.restaurantbackend.service;

import com.zihao.restaurantbackend.entity.MenuItem;
import com.zihao.restaurantbackend.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for menu-related business logic
 */
@Service
@RequiredArgsConstructor
public class MenuService {
    
    private final MenuItemRepository menuItemRepository;
    
    /**
     * Get all menu items
     * @return List of all menu items
     */
    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }
    
    /**
     * Get a menu item by ID
     * @param id Menu item ID
     * @return Optional containing the menu item if found
     */
    public Optional<MenuItem> getMenuItemById(Long id) {
        return menuItemRepository.findById(id);
    }
}