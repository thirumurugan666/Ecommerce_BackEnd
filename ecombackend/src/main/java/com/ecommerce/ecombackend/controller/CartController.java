package com.ecommerce.ecombackend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecombackend.model.Cart;
import com.ecommerce.ecombackend.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartController {
   @Autowired
   private CartService cart_service;
   @PostMapping("/add")
   public ResponseEntity<String> addCartProduct(@RequestBody Cart cart , @RequestParam int userid , @RequestParam int productid )
   {
       return cart_service.addCartProduct(cart , userid,productid);
   }
   @DeleteMapping("/delete/{id}")
   public ResponseEntity<String> delete(@PathVariable int id)
   {
      return cart_service.delete(id);
   }
   @GetMapping("/order/{cartid}")
   public ResponseEntity<String> CartOrder(@PathVariable int cartid)
   {
      return cart_service.CartOrder(cartid);
   }
   @GetMapping("/orderAll/{userid}")
   public ResponseEntity<String> orderAll(@PathVariable int userid)
   {
       return cart_service.orderAll(userid);
   }
   //@PutMapping("/update")
   // public String updateCart(@RequestBody Cart cart)
   // {
   //    return cart_service.update(cart);
   // }
}
