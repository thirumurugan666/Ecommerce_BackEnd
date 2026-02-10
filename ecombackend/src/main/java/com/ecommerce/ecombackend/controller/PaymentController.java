package com.ecommerce.ecombackend.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecombackend.repository.TransactionRepo;



@RestController
@RequestMapping("/payment")
public class PaymentController {
   @Autowired 
   private TransactionRepo trans_repo;
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id)
    {
        trans_repo.deleteById(id);
        return "deleted..."; 
    }
}
