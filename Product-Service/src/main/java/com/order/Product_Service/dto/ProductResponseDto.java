package com.order.Product_Service.dto;

public record ProductResponseDto(

        Long id,
        String name,
        String description,
        Double price,
        Integer quantity,
        String category
) {}