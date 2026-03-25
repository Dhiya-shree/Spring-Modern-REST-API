package com.mvc.todo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@ControllerAdvice
public class ExceptionHandlerAdvice {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ExceptionResponse> handleException(ResponseStatusException ex){
        HttpStatus status=HttpStatus.valueOf(ex.getStatusCode().value());
        return new ResponseEntity<>(new ExceptionResponse(status,ex.getMessage(), LocalDateTime.now()),status);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleAllException(Exception ex){
        return new ResponseEntity<>(new ExceptionResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), LocalDateTime.now()),HttpStatus.BAD_REQUEST);
    }
}
