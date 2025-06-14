package com.example.Order_Service.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Transient;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Represents the structure of an error returned by the API in case of
 * exception.
 * Commonly used in global exception handling for consistent error response
 * format.
 */
@Data
@Builder
@Schema(description = "Standard error response model for API exceptions")
public class ErrorEntityModel {

        @Schema(description = "The timestamp when the error occurred", example = "2025-06-14T10:30:00")
        private LocalDateTime localDateTime;

        @Schema(description = "Detailed error message explaining the cause", example = "Order not found with ID: 102")
        private String message;

        @Transient
        @Schema(description = "Author of the error (useful in debugging)", example = "OrderService-System")
        private String errorAuthor;

        @Schema(description = "HTTP status code associated with the error", example = "404")
        private int httpStatus;
}
