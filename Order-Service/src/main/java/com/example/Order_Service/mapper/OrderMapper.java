package com.example.Order_Service.mapper;

import org.springframework.stereotype.Component;

import com.example.Order_Service.Dto.OrderRequestDto;
import com.example.Order_Service.Dto.OrderResponseDto;
import com.example.Order_Service.model.OrderModel;

/**
 * Mapper for converting between Order DTOs and Order entity.
 * 
 * <p>
 * This class handles the transformation between the
 * OrderRequestDto and OrderModel entities, as well as between
 * OrderModel entities and OrderResponseDto for API responses.
 * </p>
 * 
 * <p>
 * Ensures separation between persistence models and API contract.
 * </p>
 */
@Component
public class OrderMapper {

    /**
     * Converts OrderRequestDto to OrderModel entity.
     * 
     * @param dto the order request DTO
     * @return the corresponding OrderModel entity or null if dto is null
     */
    public OrderModel toEntity(OrderRequestDto dto) {
        if (dto == null)
            return null;

        OrderModel entity = new OrderModel();
        entity.setName(dto.name());
        entity.setLibeller(dto.libeller());
        entity.setNumber(dto.number());
        return entity;
    }

    /**
     * Converts OrderModel entity to OrderResponseDto.
     * 
     * @param entity the OrderModel entity
     * @return the corresponding OrderResponseDto or null if entity is null
     */
    public OrderResponseDto toDto(OrderModel entity) {
        if (entity == null)
            return null;
            
        return new OrderResponseDto(
                entity.getId_Order(),
                entity.getName(),
                entity.getLibeller(),
                entity.getNumber());
    }

}
