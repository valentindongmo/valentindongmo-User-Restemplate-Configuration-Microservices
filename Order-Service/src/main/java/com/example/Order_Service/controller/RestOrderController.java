package com.example.Order_Service.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
public class RestOrderController {

    private final RestTemplate restTemplate;

    public RestOrderController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    @GetMapping("/products")
    public ResponseEntity<?> getAllProducts() {
        String productUrl = "http://PRODUCT-SERVICE/api/products";
        Object[] products = restTemplate.getForObject(productUrl, Object[].class);
        return ResponseEntity.ok(products);
    }

}
