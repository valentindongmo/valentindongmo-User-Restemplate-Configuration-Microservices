package com.example.consulting.exeption;

public class RoleNotFoundException extends RuntimeException {

    public RoleNotFoundException(Integer RoleId) {
        super("role not found " + RoleId);
    }
}
