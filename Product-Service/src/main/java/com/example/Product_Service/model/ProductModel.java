package com.example.Product_Service.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ProductService")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Représente un produit dans le catalogue")
public class ProductModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identifiant unique du produit", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Column(name = "NAME")
    @Schema(description = "Nom du produit", example = "Ordinateur portable Lenovo ThinkPad")
    private String name;

    @Column(name = "PRICE")
    @Schema(description = "Prix du produit en euros", example = "799")
    private int price;
}
