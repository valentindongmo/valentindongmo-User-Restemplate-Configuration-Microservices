package com.example.Product_Service.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.Product_Service.model.ErrorEntityModel;

@ControllerAdvice
public class GlobalExceptionHandler {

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
