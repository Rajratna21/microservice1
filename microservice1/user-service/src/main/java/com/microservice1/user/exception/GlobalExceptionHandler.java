package com.microservice1.user.exception;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateEmailException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateEmail(DuplicateEmailException dupExp)
    {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorResponse(HttpStatus.CONFLICT.value(),dupExp.getMessage(),LocalDateTime.now()));
    }
    @ExceptionHandler(BadCredentialsException.class)
    public  ResponseEntity<ErrorResponse> handleBadCredentials(BadCredentialsException badExp)
    {
        return  ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponse(HttpStatus.UNAUTHORIZED.value(),badExp.getMessage(),LocalDateTime.now()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleValidations(MethodArgumentNotValidException exp)
    {
        HashMap<String, String> errors= new HashMap<>();
       exp.getBindingResult().getAllErrors().forEach(error ->{
           String fieldName= ((FieldError)error).getField();
           errors.put(fieldName,error.getDefaultMessage());
       });
        HashMap<String,Object> response=new HashMap<>();
        response.put("statusCode",400);
        response.put("errors",errors);
        response.put("timestamp",LocalDateTime.now());
        return ResponseEntity.badRequest().body(response);

    }

    public record ErrorResponse(int status,String message,LocalDateTime time ){}
}
