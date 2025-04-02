package com.example.Product_Service.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ProductService")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class ProductModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_Product;

    @Column(name = "NAME")
    private String name;

    @Column(name = "LIBELLER")
    private String libeller;

    @Column(name = "TYPE")
    private String type;

    @Column(name = "QUANTITY")
    private int quantity;

    private int price;


}
