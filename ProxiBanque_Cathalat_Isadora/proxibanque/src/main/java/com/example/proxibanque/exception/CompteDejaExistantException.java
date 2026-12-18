package com.example.proxibanque.exception;

public class CompteDejaExistantException extends RuntimeException {
    public CompteDejaExistantException(String message) {
        super(message);
    }
}
