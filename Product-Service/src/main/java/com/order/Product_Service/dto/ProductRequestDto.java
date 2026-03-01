package com.order.Product_Service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;


public record ProductRequestDto(

        @NotBlank(message = "Le nom est obligatoire")
        String name,

        @NotBlank(message = "La description est obligatoire")
        String description,

        @NotNull(message = "Le prix est obligatoire")
        @Positive(message = "Le prix doit être positif")
        Double price,

        @NotNull(message = "La quantité est obligatoire")
        @PositiveOrZero(message = "La quantité ne peut pas être négative")
        Integer quantity,

        @NotBlank(message = "La catégorie est obligatoire")
        String category
) {}