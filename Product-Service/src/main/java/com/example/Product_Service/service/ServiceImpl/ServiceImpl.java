package com.example.Product_Service.service.ServiceImpl;

import com.example.Product_Service.exception.ProductNotFoundException;
import com.example.Product_Service.model.ProductModel;
import com.example.Product_Service.repository.ProductRepository;
import com.example.Product_Service.service.ProductService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of the ProductService interface.
 *
 * This service handles the business logic for managing products.
 * It interacts with the ProductRepository to perform CRUD operations.
 *
 * Annotated with @Service to denote a Spring service bean and
 * @Transactional to ensure that all methods are executed within a transaction context.
 */
@Service
@Transactional
public class ServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    /**
     * Constructor injection of the ProductRepository.
     *
     * @param productRepository the repository used to access product data
     */
    public ServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Save a new product to the database.
     *
     * @param productModel the product to be saved
     * @return the saved product
     */
    @Override
    public ProductModel saveProduct(ProductModel productModel) {
        try {
            return this.productRepository.save(productModel);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /**
     * Retrieve the list of all products.
     *
     * @return a list of ProductModel
     */
    @Override
    public List<ProductModel> getProduct() {
        try {
            return this.productRepository.findAll();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /**
     * Update an existing product identified by its ID.
     *
     * @param id the ID of the product to update
     * @param productModel the updated product data
     * @return the updated product if found and valid, otherwise null
     */
    @Override
    public ProductModel updateProduct(Long id, ProductModel productModel) {
        Optional<ProductModel> foundProduct = this.productRepository.findById(id);
        if (id.equals(productModel.getId()) && foundProduct.isPresent()) {
            return this.productRepository.save(productModel);
        }
        return null;
    }

    /**
     * Delete a product by its ID.
     *
     * @param id the ID of the product to delete
     * @return true if the product was found and deleted, false otherwise
     */
    @Override
    public Boolean deleteProduct(Long id) {
        Optional<ProductModel> foundProduct = this.productRepository.findById(id);
        if (foundProduct.isPresent()) {
            ProductModel product = foundProduct.get();
            this.productRepository.delete(product);
            return true;
        }
        return false;
    }
}
