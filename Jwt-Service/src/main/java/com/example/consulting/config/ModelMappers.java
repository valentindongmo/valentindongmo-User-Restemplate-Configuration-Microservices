package com.example.consulting.config;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;


@Component
public class ModelMappers {
    @Bean
    public org.modelmapper.ModelMapper modelMapper(){
        return new org.modelmapper.ModelMapper();
    }
}
