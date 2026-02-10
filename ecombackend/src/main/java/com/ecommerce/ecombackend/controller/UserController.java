package com.ecommerce.ecombackend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecombackend.Dto.LoginModal;
import com.ecommerce.ecombackend.model.Cart;
import com.ecommerce.ecombackend.model.Order;
import com.ecommerce.ecombackend.model.Payment;
import com.ecommerce.ecombackend.model.Users;
import com.ecommerce.ecombackend.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
  @Autowired
  private UserService user_service;
  @PostMapping("/add")
  public ResponseEntity<String> addUser(@RequestBody Users user)
  {
    return user_service.addUser(user);
  }
  @PostMapping("/login")
  public ResponseEntity<String>sigin(@RequestBody LoginModal login)
  {
    return user_service.Usersigin(login);
  }
  @GetMapping("/all")
  public List<Users> getall()
  {
    return user_service.getall();
  }
  @PutMapping("/update")
  public ResponseEntity<String> updateUser(@RequestBody Users user)
  {
    return user_service.updateUser(user);
  }
  @DeleteMapping("/delete/{id}")
  public ResponseEntity<String> delete(@PathVariable int id)
  {
    return user_service.deleteUser(id);
  }
  @GetMapping("/get/{userid}")
  public ResponseEntity<Object> getUser(@PathVariable int userid)
  {
    return user_service.getUser(userid);
  }
  @GetMapping("/getcart/{userid}")
  public ResponseEntity<List<Cart>> getCart(@PathVariable int userid)
  {
      return user_service.getCart(userid);
  }
  @GetMapping("/getorders/{userid}")
  public ResponseEntity<List<Order>> getOrder(@PathVariable int userid)
  {
     return user_service.getOrder(userid);
  }
  @GetMapping("/getpayments/{userid}")
  public ResponseEntity<List<Payment>> getPayment(@PathVariable int userid)
  {
     return user_service.getPayment(userid);
  }
}
