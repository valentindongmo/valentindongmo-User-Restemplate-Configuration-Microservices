package com.example.Order_Service.Dto;

public record OrderResponseDto(
        int id_Order,
        String name,
        String libeller,
        int number) {}
