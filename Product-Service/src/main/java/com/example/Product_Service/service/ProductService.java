package com.example.Product_Service.service;

import com.example.Product_Service.model.ProductModel;

import java.util.List;

public interface ProductService {

    public ProductModel saveProduct(ProductModel productModel);

    public List<ProductModel> getProduct();

    public ProductModel updateProduct(int id, ProductModel productModel);

    public Boolean deleteProduct(int id);

    public List<ProductModel> getProductsSoldThisWeek();

    public List<ProductModel> getProductsSoldThisMonth();

    public List<ProductModel> getProductsSoldThisYear();
    
    public List<ProductModel> getProductsSoldThisDayList();

}
