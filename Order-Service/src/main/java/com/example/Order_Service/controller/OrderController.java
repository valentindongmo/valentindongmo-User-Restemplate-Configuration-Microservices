package com.example.Order_Service.controller;

import com.example.Order_Service.Dto.OrderRequestDto;
import com.example.Order_Service.Dto.OrderResponseDto;
import com.example.Order_Service.exception.OrderNotFoundException;
import com.example.Order_Service.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @Operation(summary = "Create a new order", description = "Save a new order in the system and return the saved order details.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Order created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request payload"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("/save")
    public ResponseEntity<OrderResponseDto> saveOrder(@RequestBody OrderRequestDto orderRequestDto) {
        OrderResponseDto savedOrder = orderService.saveOrder(orderRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
    }

    @Operation(summary = "Retrieve all orders", description = "Get the complete list of orders.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list of orders"),
            @ApiResponse(responseCode = "404", description = "Orders not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })

    @GetMapping
    public ResponseEntity<List<OrderResponseDto>> getOrders() {
        List<OrderResponseDto> orders = this.orderService.getOrders();
        return ResponseEntity.ok(orders);
    }

    @Operation(summary = "Update an order by ID", description = "Updates an existing order using its ID and returns the updated data.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Order successfully updated"),
            @ApiResponse(responseCode = "404", description = "Order not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<OrderResponseDto> updateOrder(@PathVariable("id") Long id,
            @RequestBody OrderRequestDto orderRequestDto) {
        try {
            OrderResponseDto updatedOrder = orderService.updateOrder(id, orderRequestDto);
            return ResponseEntity.ok(updatedOrder);
        } catch (OrderNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Operation(summary = "Delete an order by ID", description = "Deletes an order identified by its ID from the database.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Order successfully deleted"),
            @ApiResponse(responseCode = "404", description = "Order not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @DeleteMapping("/delete")
    public Boolean deleteOrder(Long id) {
        boolean foundDelete = this.orderService.deleteOrder(id);
        if (foundDelete) {
            ResponseEntity.status(HttpStatus.OK).body(foundDelete);
            return true;
        }
        return false;
    }

}
