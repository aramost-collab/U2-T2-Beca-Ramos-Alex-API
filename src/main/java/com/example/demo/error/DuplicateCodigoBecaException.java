package com.example.demo.error;

public class DuplicateCodigoBecaException extends RuntimeException {
    public DuplicateCodigoBecaException(String message) {
        super(message);
    }
}