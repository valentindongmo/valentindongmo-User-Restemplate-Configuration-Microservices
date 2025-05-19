package com.example.Order_Service.exception;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Integer OrderId){

        super("Order not found" +OrderId);
    }

}
