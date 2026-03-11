package com.example.employee_management.exception;

import org.springframework.http.HttpStatus;

public class EmployeeNotFound {
    private final String message;
    private final Throwable throwable;
    private final HttpStatus httpStatus;

    public EmployeeNotFound(String message, Throwable throwable, HttpStatus httpStatus) {
        this.message = message;
        this.throwable = throwable;
        this.httpStatus = httpStatus;
    }

    public String getMessage() {
        return message;
    }

    public Throwable getThrowable() {
        return throwable;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
