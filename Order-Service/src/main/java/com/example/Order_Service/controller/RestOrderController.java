package com.example.Order_Service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Order_Service.Dto.ProductDTO;
import com.example.Order_Service.service.ServiceClient.ProductServiceClient;

@RestController
@RequestMapping("/orders")
public class RestOrderController {

    @Autowired
    private ProductServiceClient productServiceClient;

    @GetMapping("/product/{id}")
    public ResponseEntity<ProductDTO> getProductDetails(@PathVariable Long id) {
        ProductDTO product = productServiceClient.getProductById(id);
        return ResponseEntity.ok(product);
    }

}
