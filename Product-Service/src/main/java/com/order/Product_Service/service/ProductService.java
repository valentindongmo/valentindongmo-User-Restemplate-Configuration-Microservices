package com.order.Product_Service.service;


import com.order.Product_Service.dto.ProductRequestDto;
import com.order.Product_Service.dto.ProductResponseDto;

import java.util.List;

public interface ProductService {


    List<ProductResponseDto> getAllProducts();


    ProductResponseDto getProductById(Long id);


    ProductResponseDto createProduct(ProductRequestDto request);


    ProductResponseDto updateProduct(Long id, ProductRequestDto request);


    Boolean deleteProduct(Long id);


    List<ProductResponseDto> getProductsByCategory(String category);
}