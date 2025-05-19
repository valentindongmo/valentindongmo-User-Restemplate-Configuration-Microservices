package com.example.Order_Service.service;

import com.example.Order_Service.Dto.OrderRequestDto;
import com.example.Order_Service.Dto.OrderResponseDto;

import java.util.List;

public interface OrderService {

    public OrderResponseDto saveOrder(OrderRequestDto orderRequestDto);

    public List<OrderResponseDto> getOrders();

    public OrderResponseDto updateOrder(int id, OrderRequestDto orderRequestDto);

    public boolean deleteOrder(int id);

}
