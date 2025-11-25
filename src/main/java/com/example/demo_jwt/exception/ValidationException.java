package com.example.demo_jwt.exception;

public class ValidationException extends RuntimeException{
   public ValidationException(String msg){
        super(msg);
    }
}
