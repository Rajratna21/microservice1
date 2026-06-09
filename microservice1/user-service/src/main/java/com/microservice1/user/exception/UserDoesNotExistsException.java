package com.microservice1.user.exception;

public class UserDoesNotExistsException extends RuntimeException {
    public UserDoesNotExistsException(String message)
    {
        super(message);
    }
}
