package com.example.Order_Service.Dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO used for creating or updating an Order.
 * Encapsulates all necessary data required for an order request.
 */
@Schema(description = "Data Transfer Object for creating or updating an Order")
public record OrderRequestDto(

                @Schema(description = "Name of the client placing the order", example = "John Doe") String name,

                @Schema(description = "Description or label of the order", example = "Order for electronics") String libeller,

                @Schema(description = "Number of items ordered", example = "5") int number

) {
}
