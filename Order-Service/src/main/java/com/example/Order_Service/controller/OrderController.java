package com.example.Order_Service.controller;

import com.example.Order_Service.Dto.OrderRequestDto;
import com.example.Order_Service.Dto.OrderResponseDto;
import com.example.Order_Service.exception.OrderNotFoundException;
import com.example.Order_Service.model.OrderModel;
import com.example.Order_Service.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/save")
    public ResponseEntity<OrderResponseDto> saveOrder(@RequestBody OrderRequestDto orderRequestDto) {
        OrderResponseDto savedOrder = orderService.saveOrder(orderRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDto>> getOrders() {
        List<OrderResponseDto> orders = this.orderService.getOrders();
        return ResponseEntity.ok(orders);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<OrderResponseDto> updateOrder(@PathVariable("id") int id,
            @RequestBody OrderRequestDto orderRequestDto) {
        try {
            OrderResponseDto updatedOrder = orderService.updateOrder(id, orderRequestDto);
            return ResponseEntity.ok(updatedOrder);
        } catch (OrderNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/delete")
    public Boolean deleteOrder(int id) {
        boolean foundDelete = this.orderService.deleteOrder(id);
        if (foundDelete) {
            ResponseEntity.status(HttpStatus.OK).body(foundDelete);
            return true;
        }
        return false;
    }

}
