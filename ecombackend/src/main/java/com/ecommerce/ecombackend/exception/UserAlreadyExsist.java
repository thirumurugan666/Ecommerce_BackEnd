package com.ecommerce.ecombackend.exception;

public class UserAlreadyExsist extends RuntimeException {
     public UserAlreadyExsist(String message)
     {
         super(message);
     }
}
