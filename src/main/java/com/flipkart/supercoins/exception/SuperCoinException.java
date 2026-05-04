package com.flipkart.supercoins.exception;

public class SuperCoinException extends RuntimeException {
    
    public SuperCoinException(String message) {
        super(message);
    }

    public SuperCoinException(String message, Throwable cause) {
        super(message, cause);
    }
}