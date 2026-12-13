package com.example.demo.error;

public class BecaNotFoundException extends RuntimeException {
    public BecaNotFoundException(String message) {
        super(message);
    }
}