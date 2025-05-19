package com.example.consulting.exeption;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(Integer UserId) {

        super("not found user:" + UserId);

    }

}
