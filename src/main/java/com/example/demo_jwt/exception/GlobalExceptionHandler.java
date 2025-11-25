package com.example.demo_jwt.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String,String>> runtimeException(Exception e){
        return new ResponseEntity<>(Map.of("RunTimeException",e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<Map<String,String>> validationException(Exception e){
        return new ResponseEntity<>(Map.of("validationException:",e.getMessage()),HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,String>> globalException(Exception e){
        return new ResponseEntity<>(Map.of("error",e.getMessage()),HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
