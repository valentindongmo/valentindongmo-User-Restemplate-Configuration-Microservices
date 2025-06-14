package com.example.Product_Service.exception;

/**
 * Custom exception thrown when a product with a specified ID is not found in the system.
 * 
 * This exception extends RuntimeException and provides a clear error message indicating
 * the missing product's ID.
 */
public class ProductNotFoundException extends RuntimeException {

    /**
     * Constructs a new ProductNotFoundException with a detailed message.
     *
     * @param productId The ID of the product that was not found.
     */
    public ProductNotFoundException(Integer productId) {
        super("Product not found with ID: " + productId);
    }
}
