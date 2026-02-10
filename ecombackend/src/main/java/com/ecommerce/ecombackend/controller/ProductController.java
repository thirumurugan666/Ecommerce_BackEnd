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

import com.ecommerce.ecombackend.model.Product;
import com.ecommerce.ecombackend.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
     @Autowired
     private ProductService product_service;
     @PostMapping("/add/{id}") // admin id 
     public ResponseEntity<String> addProduct(@RequestBody Product product , @PathVariable int id)
     {
          return product_service.addProduct(product,id);
     }
     @GetMapping("")
     public List<Product>allProduct()
     {
          return product_service.allProduct();
     }
     @PutMapping("/update")
     public ResponseEntity<String> updateProduct(@RequestBody Product product)
     {
          return product_service.update(product);
     }
     @DeleteMapping("/delete/{id}")
     public ResponseEntity<String> deleteProduct(@PathVariable int id)
     {
          return product_service.delete( id);
          
          
     }
}
