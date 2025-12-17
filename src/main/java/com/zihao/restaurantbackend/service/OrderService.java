package com.zihao.restaurantbackend.service;

import com.zihao.restaurantbackend.entity.MenuItem;
import com.zihao.restaurantbackend.entity.Order;
import com.zihao.restaurantbackend.entity.OrderItem;
import com.zihao.restaurantbackend.repository.MenuItemRepository;
import com.zihao.restaurantbackend.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service class for order-related business logic
 */
@Service
@RequiredArgsConstructor
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final MenuItemRepository menuItemRepository;
    
    /**
     * Create a new order
     * @param orderItems Map of menu item ID to quantity
     * @return Created order
     * @throws RuntimeException if menu item not found
     */
    @Transactional
    public Order createOrder(Map<Long, Integer> orderItems) {
        Order order = new Order();
        double totalAmount = 0.0;
        
        for (Map.Entry<Long, Integer> entry : orderItems.entrySet()) {
            Long menuItemId = entry.getKey();
            Integer quantity = entry.getValue();
            
            // Find menu item
            MenuItem menuItem = menuItemRepository.findById(menuItemId)
                    .orElseThrow(() -> new RuntimeException("Menu item not found with id: " + menuItemId));
            
            // Create order item
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setMenuItem(menuItem);
            orderItem.setQuantity(quantity);
            orderItem.setItemPrice(menuItem.getPrice());
            
            order.getOrderItems().add(orderItem);
            totalAmount += menuItem.getPrice() * quantity;
        }
        
        order.setTotalAmount(totalAmount);
        return orderRepository.save(order);
    }
    
    /**
     * Get all orders
     * @return List of all orders
     */
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    /**
     * Get an order by ID
     * @param id Order ID
     * @return Optional containing the order if found
     */
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }
}