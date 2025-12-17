package com.zihao.restaurantbackend.repository;

import com.zihao.restaurantbackend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Order entity
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // JpaRepository provides basic CRUD operations
    // Additional custom queries can be added here if needed
}