package com.example.petadopterproject.exception.custom;

public class AdopterNotFoundException extends RuntimeException {
    public AdopterNotFoundException(String message) {
        super(message);
    }
}
