package com.micro.user.exception;

import com.micro.user.io.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice

public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<?> handleUserNotFoundException(UserNotFoundException e) {
        String mess = e.getMessage();
//        ApiResponse apiResponse = ApiResponse.builder()
//                .message(mess)
//                .status(HttpStatus.NOT_FOUND)
//                .build();

        ApiResponse apiResponse= new ApiResponse();
        apiResponse.setMessage(mess);
        apiResponse.setStatus(HttpStatus.NOT_FOUND);
        apiResponse.setSuccess(true);
        return new ResponseEntity<>(apiResponse,HttpStatus.NOT_FOUND);
    }
}





