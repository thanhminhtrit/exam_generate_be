package com.sba301.exam_generate.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;


public class InputException extends RuntimeException {
    private String message;
    public InputException(String message) {
        super(message);
        this.message = message;
    }
}