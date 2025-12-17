package com.zihao.restaurantbackend.repository;

import com.zihao.restaurantbackend.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for OrderItem entity
 */
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    // JpaRepository provides basic CRUD operations
    // Additional custom queries can be added here if needed
}