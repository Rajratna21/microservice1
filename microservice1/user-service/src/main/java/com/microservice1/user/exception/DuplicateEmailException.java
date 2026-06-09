package com.microservice1.user.exception;

public class DuplicateEmailException extends  RuntimeException{

    public  DuplicateEmailException(String message)
    {
        super(message);
    }

}
