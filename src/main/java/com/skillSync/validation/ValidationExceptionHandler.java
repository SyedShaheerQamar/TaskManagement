package com.skillSync.validation;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ValidationExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleInvalidValidation(MethodArgumentNotValidException exception) {
        Map<String, String> ex = new HashMap<>();

        exception.getBindingResult().getFieldErrors().forEach(fieldError -> {
            ex.put(fieldError.getField(), fieldError.getDefaultMessage());
        });

        return ex;
    }
}
