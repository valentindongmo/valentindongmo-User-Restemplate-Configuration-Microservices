package com.example.Order_Service.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "OrderService")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_Order;

    @Column(name = "NAME")
    private String name;

    @Column(name = "LIBELLER")
    private String libeller;

    @Column(name = "NUMBER")
    private int number;

}
