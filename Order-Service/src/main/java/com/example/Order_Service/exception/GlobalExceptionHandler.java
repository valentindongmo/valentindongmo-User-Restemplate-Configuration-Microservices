package com.example.Order_Service.exception;

import java.time.LocalDateTime;

import com.example.Order_Service.exception.ErrorEntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Global exception handler for Order-Service.
 * Captures and formats exceptions into structured API responses.
 */
@ControllerAdvice
@Hidden // Hides this internal handler from Swagger UI but ensures clean documentation
        // elsewhere
public class GlobalExceptionHandler {

    /**
     * Handles OrderNotFoundException and returns a structured error response.
     *
     * @param exception the thrown OrderNotFoundException
     * @return ResponseEntity containing error details and HTTP 404 status
     */
    @ExceptionHandler(OrderNotFoundException.class)
    @ApiResponse(responseCode = "404", description = "Order not found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorEntityModel.class)))
    public ResponseEntity<ErrorEntityModel> handleOrderNotFoundException(OrderNotFoundException exception) {
        ErrorEntityModel error = ErrorEntityModel.builder()
                .localDateTime(LocalDateTime.now())
                .message(exception.getMessage())
                .httpStatus(HttpStatus.NOT_FOUND.value())
                .errorAuthor("Order-Service")
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
