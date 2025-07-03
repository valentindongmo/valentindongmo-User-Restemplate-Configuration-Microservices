package com.example.Order_Service.Dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO used for returning order details in API responses.
 * This object represents the structure of the order data sent back to the
 * client.
 */
@Schema(description = "Data Transfer Object for returning order details")
public record OrderResponseDto(

                @Schema(description = "Unique identifier of the order", example = "1001") Long id_Order,

                @Schema(description = "Name of the client or customer", example = "Alice Smith") String name,

                @Schema(description = "Label or description of the order", example = "Office furniture purchase") String libeller,

                @Schema(description = "Total quantity of products in the order", example = "10") int number

) {
}
