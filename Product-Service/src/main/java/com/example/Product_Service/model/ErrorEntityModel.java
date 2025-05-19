package com.example.Product_Service.model;

import java.time.LocalDateTime;

import jakarta.persistence.Transient;
import lombok.Builder;

@Builder
public record ErrorEntityModel(

        LocalDateTime localDateTime,
        String message,
        @Transient String errorAuthor,
        int httpStatus

) {

}
