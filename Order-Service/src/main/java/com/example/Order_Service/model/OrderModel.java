package com.example.Order_Service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity representing an Order in the OrderService microservice.
 * 
 * <p>
 * This entity maps to the "OrderService" table in the database and
 * holds the essential information for an order including its ID, name,
 * description (libeller), and quantity.
 * </p>
 * 
 * <p>
 * Annotations used:
 * </p>
 * <ul>
 * <li>@Entity marks this class as a JPA entity.</li>
 * <li>@Table specifies the table name in the database.</li>
 * <li>@Id and @GeneratedValue define the primary key with auto-increment
 * strategy.</li>
 * <li>@Column customizes the column names in the database.</li>
 * <li>Lombok annotations (@Data, @AllArgsConstructor, @NoArgsConstructor)
 * generate boilerplate code automatically.</li>
 * </ul>
 */
@Entity
@Table(name = "OrderService")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderModel {

    /**
     * Unique identifier for the order.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Order;

    /**
     * Name associated with the order.
     */
    @Column(name = "NAME")
    private String name;

    /**
     * Description or label of the order.
     */
    @Column(name = "LIBELLER")
    private String libeller;

    /**
     * Number of items in the order.
     */
    @Column(name = "NUMBER")
    private int number;
}
