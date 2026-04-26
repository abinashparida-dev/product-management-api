package com.project.productapi.exception;

public class ProductAlreadyExistExceptiom extends RuntimeException {
    public ProductAlreadyExistExceptiom(String message) {
        super(message);
    }
}
