package com.example.Order_Service.exception;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Custom exception thrown when an Order with a given ID is not found.
 */
@Schema(description = "Exception thrown when a requested order does not exist in the system.")
public class OrderNotFoundException extends RuntimeException {

    /**
     * Constructs a new OrderNotFoundException with a detailed message.
     *
     * @param orderId the ID of the order that was not found
     */
    public OrderNotFoundException(Integer orderId) {
        super("Order not found with ID: " + orderId);
    }
}
