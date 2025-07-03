package com.example.Product_Service.model;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Transient;
import lombok.Builder;

/**
 * Représente un modèle d'erreur pour fournir des réponses structurées lors d'exceptions.
 */
@Builder
@Schema(description = "Modèle standard de réponse en cas d'erreur")
public record ErrorEntityModel(

    @Schema(
        description = "Date et heure de l'erreur",
        example = "2025-06-14T13:45:00"
    )
    LocalDateTime localDateTime,

    @Schema(
        description = "Message d'erreur détaillé",
        example = "Le produit demandé n'existe pas"
    )
    String message,

    @Schema(
        description = "Auteur technique ou système de l'erreur",
        example = "Product-Service",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    @Transient
    String errorAuthor,

    @Schema(
        description = "Code HTTP correspondant à l'erreur",
        example = "404"
    )
    int httpStatus

) {}
