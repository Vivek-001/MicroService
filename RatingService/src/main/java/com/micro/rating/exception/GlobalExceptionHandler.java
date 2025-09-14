package com.micro.rating.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(ResourceNotFoundException.class)
    ResponseEntity<?> handleException(ResourceNotFoundException ex){
    Map<String, Object> mp= new HashMap<>();
    mp.put("message", ex.getMessage());
    mp.put("Success", "True");
    mp.put("Status", HttpStatus.NOT_FOUND);
    return new ResponseEntity<>(mp, HttpStatus.NOT_FOUND);
}

}
