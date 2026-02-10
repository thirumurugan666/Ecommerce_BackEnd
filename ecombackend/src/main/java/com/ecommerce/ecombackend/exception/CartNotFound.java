package com.ecommerce.ecombackend.exception;

public class CartNotFound  extends RuntimeException{
    public CartNotFound(String message)
    {
        super(message);
    }
}
