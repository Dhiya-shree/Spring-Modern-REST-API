package com.mvc.todo.exception;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public class ExceptionResponse {

    private HttpStatus status;
    private String message;
    private LocalDateTime timeStamp;

    public ExceptionResponse(HttpStatus status, String message, LocalDateTime timeStamp) {
        this.status = status;
        this.message = message;
        this.timeStamp = timeStamp;
    }
}
