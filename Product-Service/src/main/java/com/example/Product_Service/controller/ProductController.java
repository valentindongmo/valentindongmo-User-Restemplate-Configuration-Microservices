package com.example.Product_Service.controller;

import com.example.Product_Service.model.ErrorEntityModel;
import com.example.Product_Service.model.ProductModel;
import com.example.Product_Service.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

    @Operation(summary = "Create a new product", description = "Saves a new product to the system and returns the saved entity")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Product successfully created", content = @Content(schema = @Schema(implementation = ProductModel.class))),
            @ApiResponse(responseCode = "400", description = "Bad request - invalid or incomplete data", content = @Content(schema = @Schema(implementation = ErrorEntityModel.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(schema = @Schema(implementation = ErrorEntityModel.class)))
    })
    @PostMapping("/save")
    public ResponseEntity<ProductModel> saveProduct(@RequestBody ProductModel productModel) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.productService.saveProduct(productModel));
    }

    @Operation(summary = "Retrieve all products", description = "Fetches the complete list of products stored in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of products successfully retrieved", content = @Content(schema = @Schema(implementation = ProductModel.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(schema = @Schema(implementation = ErrorEntityModel.class)))
    })
    @GetMapping
    public ResponseEntity<List<ProductModel>> getProduct() {
        return ResponseEntity.status(HttpStatus.OK).body(this.productService.getProduct());
    }

    @Operation(summary = "Update a product by ID", description = "Updates an existing product based on the provided ID and product data")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product successfully updated", content = @Content(schema = @Schema(implementation = ProductModel.class))),
            @ApiResponse(responseCode = "404", description = "Product not found with the provided ID", content = @Content(schema = @Schema(implementation = ErrorEntityModel.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content(schema = @Schema(implementation = ErrorEntityModel.class)))
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<ProductModel> updateProduct(@PathVariable("id") Long id, ProductModel productModel) {
        ProductModel foundProduct = this.productService.updateProduct(id, productModel);
        if (foundProduct != null) {
            return ResponseEntity.status(HttpStatus.OK).body(productModel);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(productModel);
    }
}
