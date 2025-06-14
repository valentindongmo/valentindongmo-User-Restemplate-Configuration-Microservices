package com.example.Product_Service.exception;

import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.example.Product_Service.model.ErrorEntityModel;

/**
 * GlobalExceptionHandler handles exceptions thrown across the entire application in a centralized manner.
 * This class uses @ControllerAdvice to intercept specific exceptions and return custom HTTP responses.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles ProductNotFoundException exceptions thrown when a requested product is not found.
     * Constructs a standardized error response containing a timestamp, error message, and HTTP status code.
     *
     * @param exception The ProductNotFoundException instance thrown by the application.
     * @return ResponseEntity containing an ErrorEntityModel with HTTP status 404 (Not Found).
     */
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorEntityModel> ProductNotFoundException(ProductNotFoundException exception) {
        ErrorEntityModel error = ErrorEntityModel.builder()
                .localDateTime(LocalDateTime.now())
                .message(exception.getMessage())
                .httpStatus(HttpStatus.NOT_FOUND.value())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(error);
    }
}
