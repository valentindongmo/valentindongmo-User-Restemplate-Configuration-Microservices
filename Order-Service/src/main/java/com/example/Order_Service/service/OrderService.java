package com.example.Order_Service.service;

import com.example.Order_Service.Dto.OrderRequestDto;
import com.example.Order_Service.Dto.OrderResponseDto;

import java.util.List;

/**
 * Service interface defining the operations for managing orders.
 * 
 * <p>
 * This interface declares the core business methods for the OrderService
 * microservice,
 * including creation, retrieval, update, and deletion of orders.
 * </p>
 * 
 * <p>
 * Each method uses DTOs to encapsulate request and response data,
 * ensuring a clean separation between the API layer and persistence models.
 * </p>
 */
public interface OrderService {

    /**
     * Creates and saves a new order.
     * 
     * @param orderRequestDto the order data transfer object containing order
     *                        details
     * @return the saved order represented as an OrderResponseDto
     */
    public OrderResponseDto saveOrder(OrderRequestDto orderRequestDto);

    /**
     * Retrieves all orders.
     * 
     * @return a list of OrderResponseDto representing all existing orders
     */
    public List<OrderResponseDto> getOrders();

    /**
     * Updates an existing order identified by its ID.
     * 
     * @param id              the unique identifier of the order to update
     * @param orderRequestDto the DTO containing updated order details
     * @return the updated order as an OrderResponseDto
     */
    public OrderResponseDto updateOrder(Long id, OrderRequestDto orderRequestDto);

    /**
     * Deletes an order by its ID.
     * 
     * @param id the unique identifier of the order to delete
     * @return true if the order was deleted successfully, false otherwise
     */
    public boolean deleteOrder(Long id);
}
