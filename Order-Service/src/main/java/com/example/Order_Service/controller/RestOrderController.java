package com.example.Order_Service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/orders")
public class RestOrderController {

    private final RestTemplate restTemplate;

    public RestOrderController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Operation(summary = "Fetch all products from Product-Service", description = "Uses RestTemplate to retrieve the list of all products from the Product microservice registered with Eureka")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of products retrieved successfully"),
            @ApiResponse(responseCode = "500", description = "Internal server error while retrieving products")
    })
    @GetMapping("/products")
    public ResponseEntity<?> getAllProducts() {
        String productUrl = "http://PRODUCT-SERVICE/api/products";
        Object[] products = restTemplate.getForObject(productUrl, Object[].class);
        return ResponseEntity.ok(products);
    }

}
