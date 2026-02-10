package com.ecommerce.ecombackend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecombackend.model.Order;
import com.ecommerce.ecombackend.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
   @Autowired
   private OrderService order_service;
   @PostMapping("/ordernow")
   public ResponseEntity<String> orderNow(@RequestBody Order order , @RequestParam int userid,@RequestParam int productid)
   {
      return order_service.orderNow(order,userid,productid);
   }
   @DeleteMapping("/deleteorder/{orderid}")
   public ResponseEntity<String>  deleteOrder(@PathVariable int orderid )
   {
      return order_service.deleteorder(orderid);
   }
}
