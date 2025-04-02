package com.example.Product_Service.service;


import com.example.Product_Service.model.ProductModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {

    public ProductModel saveProduct(ProductModel productModel);

    public List<ProductModel> getProduct();

    public ProductModel updateProduct(int id, ProductModel productModel);

    public Boolean deleteProduct(int id);
}
