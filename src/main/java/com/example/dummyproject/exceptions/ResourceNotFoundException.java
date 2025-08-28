package com.example.dummyproject.exceptions;

public class ResourceNotFoundException extends Exception{
    String errorMessage;

    public ResourceNotFoundException(String message, String errorMessage) {
        super(message);
        this.errorMessage = errorMessage;
    }
}
