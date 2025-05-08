package com.example.Product_Service.controller;


import com.example.Product_Service.model.ProductModel;
import com.example.Product_Service.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {


    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/save")
    public ResponseEntity<ProductModel> saveProduct(@RequestBody ProductModel productModel) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.productService.saveProduct(productModel));
    }

    @GetMapping
    public ResponseEntity<List<ProductModel>> getProduct() {
        return ResponseEntity.status(HttpStatus.OK).body(this.productService.getProduct());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ProductModel> updateProduct(@PathVariable("id") int id, ProductModel productModel) {
        ProductModel foundProduct = this.productService.updateProduct(id, productModel);
        if (foundProduct != null) {
            return ResponseEntity.status(HttpStatus.OK).body(productModel);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(productModel);
    }
}
