package com.example.Order_Service.mapper;

import org.springframework.stereotype.Component;

import com.example.Order_Service.Dto.OrderRequestDto;
import com.example.Order_Service.Dto.OrderResponseDto;
import com.example.Order_Service.model.OrderModel;


@Component
public class OrderMapper {

    public OrderModel toEntity(OrderRequestDto dto) {
        if (dto == null) return null;

        OrderModel entity = new OrderModel();
        entity.setName(dto.name());
        entity.setLibeller(dto.libeller());
        entity.setNumber(dto.number());
        return entity;
    }

    public OrderResponseDto toDto(OrderModel entity) {
        if (entity == null) return null;

        return new OrderResponseDto(
                entity.getId_Order(),
                entity.getName(),
                entity.getLibeller(),
                entity.getNumber()
        );
    }
}
