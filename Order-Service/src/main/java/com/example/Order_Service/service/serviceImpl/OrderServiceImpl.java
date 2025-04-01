package com.example.Order_Service.service.serviceImpl;


import com.example.Order_Service.model.OrderModel;
import com.example.Order_Service.repository.OrderRepository;
import com.example.Order_Service.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {


    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public OrderModel saveOrder(OrderModel orderModel) {
        return this.orderRepository.save(orderModel);
    }

    @Override
    public List<OrderModel> getOrder() {
        return this.orderRepository.findAll();
    }

    @Override
    public OrderModel updateOrder(int id, OrderModel orderModel) {
        Optional<OrderModel> foundOrder = this.orderRepository.findById(id);
        if (id == orderModel.getId_Order() && foundOrder.isPresent()) {
            return this.orderRepository.save(orderModel);
        }
        return null;
    }

    @Override
    public Boolean deleteOrder(int id) {
        Optional<OrderModel> foundOrder = this.orderRepository.findById(id);
        if (foundOrder.isPresent()) {
            OrderModel u = foundOrder.get();
            this.orderRepository.delete(u);
            return true;
        }
        return null;
    }
}
