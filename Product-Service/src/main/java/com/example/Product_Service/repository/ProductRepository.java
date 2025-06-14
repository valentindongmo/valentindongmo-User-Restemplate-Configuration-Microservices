package com.example.Product_Service.repository;

import com.example.Product_Service.model.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Product entities.
 * 
 * Extends JpaRepository to provide CRUD operations and
 * query capabilities on the ProductModel entity.
 * 
 * This interface allows interaction with the underlying
 * database without requiring boilerplate code.
 */
@Repository
public interface ProductRepository extends JpaRepository<ProductModel, Long> {
}
