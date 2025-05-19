package com.example.Order_Service.service.serviceImpl;

import com.example.Order_Service.Dto.OrderRequestDto;
import com.example.Order_Service.Dto.OrderResponseDto;
import com.example.Order_Service.exception.OrderNotFoundException;
import com.example.Order_Service.mapper.OrderMapper;
import com.example.Order_Service.model.OrderModel;
import com.example.Order_Service.repository.OrderRepository;
import com.example.Order_Service.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderServiceImpl(OrderRepository orderRepository, OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
    }

    @Override
    public OrderResponseDto saveOrder(OrderRequestDto orderRequestDto) {
        try {
            OrderModel entity = orderMapper.toEntity(orderRequestDto);
            OrderModel saved = orderRepository.save(entity);
            return orderMapper.toDto(saved);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<OrderResponseDto> getOrders() {
        try {
            List<OrderModel> orders = this.orderRepository.findAll();
            return orders.stream()
                    .map(orderMapper::toDto)
                    .toList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public OrderResponseDto updateOrder(int id, OrderRequestDto orderRequestDto) {
        Optional<OrderModel> foundOrder = this.orderRepository.findById(id);
        if (foundOrder.isPresent()) {
            OrderModel updatedOrder = orderMapper.toEntity(orderRequestDto);
            updatedOrder.setId_Order(id);
            OrderModel savedOrder = orderRepository.save(updatedOrder);
            return orderMapper.toDto(savedOrder);
        }

        throw new OrderNotFoundException(id);
    }

    @Override
    public boolean deleteOrder(int id) {
        Optional<OrderModel> foundOrder = this.orderRepository.findById(id);
        if (foundOrder.isPresent()) {
            OrderModel u = foundOrder.get();
            this.orderRepository.delete(u);
            return true;
        }
        throw new OrderNotFoundException(id);
    }
}
