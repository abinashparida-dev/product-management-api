package com.project.productapi.exception;

public class NoProductsFound extends RuntimeException {
    public NoProductsFound(String message) {
        super(message);
    }
}
