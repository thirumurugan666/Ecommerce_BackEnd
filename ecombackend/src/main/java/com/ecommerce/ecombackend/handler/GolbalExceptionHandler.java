package com.ecommerce.ecombackend.handler;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ecommerce.ecombackend.exception.CartNotFound;
import com.ecommerce.ecombackend.exception.OrderNotAvaliable;
import com.ecommerce.ecombackend.exception.ProductNotFound;
import com.ecommerce.ecombackend.exception.QuantityNotAvaliable;
import com.ecommerce.ecombackend.exception.UserAlreadyExsist;
import com.ecommerce.ecombackend.exception.UserNotFound;

@RestControllerAdvice
public class GolbalExceptionHandler {
    @ExceptionHandler(UserAlreadyExsist.class)
    public ResponseEntity<String> handleUserAlreadyExsist(UserAlreadyExsist ex)
    {
          return ResponseEntity.status(409).body(ex.getMessage());
    }
    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<String> handleUserNotFound(UserNotFound ex)
    {
          return ResponseEntity.status(404).body(ex.getMessage());
    }
    @ExceptionHandler(ProductNotFound.class)
    public ResponseEntity<String> handleProductNotFound(ProductNotFound ex)
    {
       return ResponseEntity.status(404).body(ex.getMessage());
    }
    @ExceptionHandler(QuantityNotAvaliable.class)
    public ResponseEntity<String> handleQuantityNotAvaliable(QuantityNotAvaliable ex)
    {
      return ResponseEntity.status(409).body(ex.getMessage());
    }
    @ExceptionHandler(OrderNotAvaliable.class)
    public ResponseEntity<String>handleOrderNotAvaliable(OrderNotAvaliable ex)
    {
      return ResponseEntity.status(404).body(ex.getMessage());
    }
    @ExceptionHandler(CartNotFound.class)
    public ResponseEntity<String>handleCartNotFound(CartNotFound ex)
    {
      return ResponseEntity.status(404).body(ex.getMessage());
    }
}
