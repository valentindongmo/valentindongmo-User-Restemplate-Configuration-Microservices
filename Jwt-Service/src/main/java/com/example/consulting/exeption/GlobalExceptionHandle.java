package com.example.consulting.exeption;

import com.example.consulting.model.PatientModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandle {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<PatientModel.ErrorEntityModel> UserNotFoundException(UserNotFoundException exception) {
        PatientModel.ErrorEntityModel error = PatientModel.ErrorEntityModel.builder()
                .localDateTime(LocalDateTime.now())
                .message(exception.getMessage())
                .httpStatus(HttpStatus.NOT_FOUND.value())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(error);
}
    @ExceptionHandler(PatientNotFoundExeption.class)
    public ResponseEntity<PatientModel.ErrorEntityModel> PatientNotFoundExeption(PatientNotFoundExeption exception) {
        PatientModel.ErrorEntityModel error = PatientModel.ErrorEntityModel.builder()
                .localDateTime(LocalDateTime.now())
                .message(exception.getMessage())
                .httpStatus(HttpStatus.NOT_FOUND.value())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(error);
    }
   
}
