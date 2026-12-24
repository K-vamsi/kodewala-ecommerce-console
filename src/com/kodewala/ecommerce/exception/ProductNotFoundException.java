package com.kodewala.ecommerce.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(int productId) {
        super("Product with ID " + productId + " does not exist.");
    }
}
