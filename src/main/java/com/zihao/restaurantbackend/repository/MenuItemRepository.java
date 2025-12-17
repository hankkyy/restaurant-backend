package com.zihao.restaurantbackend.repository;

import com.zihao.restaurantbackend.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for MenuItem entity
 */
@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    // JpaRepository provides basic CRUD operations
    // Additional custom queries can be added here if needed
}