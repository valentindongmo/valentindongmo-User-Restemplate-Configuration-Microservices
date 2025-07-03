package com.example.Product_Service.service;

import com.example.Product_Service.model.ProductModel;

import java.util.List;

/**
 * Service interface for managing products.
 * Defines the core operations for product lifecycle management.
 */
public interface ProductService {

    /**
     * Save a new product.
     *
     * @param productModel the product entity to save
     * @return the saved product entity
     */
    public ProductModel saveProduct(ProductModel productModel);

    /**
     * Retrieve all products.
     *
     * @return a list of all products
     */
    public List<ProductModel> getProduct();

    /**
     * Update an existing product by its ID.
     *
     * @param id           the ID of the product to update
     * @param productModel the product data to update
     * @return the updated product if found, otherwise null
     */
    public ProductModel updateProduct(Long id, ProductModel productModel);

    /**
     * Delete a product by its ID.
     *
     * @param id the ID of the product to delete
     * @return true if the product was deleted, false otherwise
     */
    public Boolean deleteProduct(Long id);
}
