package com.micro.user.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException() {
        super("user not found in db");
    }
    public UserNotFoundException(String message) {
        super(message);
    }
}
