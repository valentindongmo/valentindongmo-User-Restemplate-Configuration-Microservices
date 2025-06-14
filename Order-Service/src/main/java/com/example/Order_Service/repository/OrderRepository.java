package com.example.Order_Service.repository;

import com.example.Order_Service.model.OrderModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing OrderModel entities.
 * 
 * <p>
 * Extends JpaRepository to provide CRUD operations and
 * pagination and sorting functionalities on OrderModel.
 * </p>
 * 
 * <p>
 * This repository interacts with the underlying database to
 * perform persistence operations for the OrderService microservice.
 * </p>
 */
@Repository
public interface OrderRepository extends JpaRepository<OrderModel, Long> {
    // JpaRepository provides all necessary methods for CRUD operations
}
