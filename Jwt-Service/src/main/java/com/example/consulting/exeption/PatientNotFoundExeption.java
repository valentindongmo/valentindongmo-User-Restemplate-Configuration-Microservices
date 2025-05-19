package com.example.consulting.exeption;

public class PatientNotFoundExeption extends RuntimeException {

    public PatientNotFoundExeption(Integer PatientId){
        super("not found patient"+PatientId);
    }
}
