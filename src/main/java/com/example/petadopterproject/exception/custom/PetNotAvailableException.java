package com.example.petadopterproject.exception.custom;

public class PetNotAvailableException extends RuntimeException {
    public PetNotAvailableException(String message) {
        super(message);
    }
}
