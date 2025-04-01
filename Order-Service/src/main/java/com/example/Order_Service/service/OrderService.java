package com.example.Order_Service.service;


import com.example.Order_Service.model.OrderModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface OrderService {
    public OrderModel saveOrder(OrderModel orderModel);

    public List<OrderModel> getOrder();

    public OrderModel updateOrder(int id, OrderModel orderModel);

    public Boolean deleteOrder(int id);

}
