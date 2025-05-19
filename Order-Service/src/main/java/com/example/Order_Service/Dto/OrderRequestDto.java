package com.example.Order_Service.Dto;

public record OrderRequestDto(
        String name,
        String libeller,
        int number
) {}
