package com.ecommerce.ecombackend.exception;

public class UserNotFound extends RuntimeException {
    public UserNotFound(String message)
    {
        super(message);
    }
}
