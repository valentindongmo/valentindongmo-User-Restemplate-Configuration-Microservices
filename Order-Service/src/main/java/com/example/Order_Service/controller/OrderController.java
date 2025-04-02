package com.example.Order_Service.controller;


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
    public ResponseEntity<OrderModel> saveOrder(@RequestBody OrderModel orderModel) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.orderService.saveOrder(orderModel));
    }

    @GetMapping
    public ResponseEntity<List<OrderModel>> getOrder() {
        return ResponseEntity.status(HttpStatus.OK).body(this.orderService.getOrder());
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<OrderModel> updateOrder(@PathVariable("id") int id, @RequestBody OrderModel orderModel) {
        OrderModel u = this.orderService.updateOrder(id, orderModel);
        if (u != null) {
            return ResponseEntity.status(HttpStatus.OK).body(u);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(u);
    }
}
