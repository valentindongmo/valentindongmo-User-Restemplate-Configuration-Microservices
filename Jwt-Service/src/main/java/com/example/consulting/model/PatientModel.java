package com.example.consulting.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "PATIENT")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PatientModel {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_Patient;

    @Column(name = "NAME")
    private String name;


    @Column(name = "EMAIL")
    private  String email;

    @Column(name = "NumberPhone")
    private int numberPhone;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "TEMPERATURE")
    private int temperature;

    @Column(name = "WEIGHT")
    private int weight;

    @Column(name = "BloodPressure")
    private int bloodPressure;


    public PatientModel( String name, String email, int numberPhone, String password, int temperature, int weight) {
        this.name = name;
        this.email = email;
        this.numberPhone = numberPhone;
        this.password = password;
        this.temperature = temperature;
        this.weight = weight;
       
    }


    @Builder
    public static record ErrorEntityModel(

            LocalDateTime localDateTime,
            String message,
            @Transient
            String errorAuthor,
            int httpStatus

    ) {
    }
}
