package com.ecommerce.ecombackend.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.ecombackend.model.Payment;
import com.ecommerce.ecombackend.model.Users;
import com.ecommerce.ecombackend.repository.TransactionRepo;
import com.ecommerce.ecombackend.repository.UserRepo;

@Service
public class PaymentService {
    @Autowired
    private TransactionRepo trans_repo;
    @Autowired
    private UserRepo user_repo;
    
   public String makePayment(int userid , int orderid , double totalprice){
    Payment payment = new Payment();
    payment.setOrderid(orderid);
    payment.setPaymentprice(totalprice);
    payment.setPaymentstatus("Success");
    Users user = user_repo.findById(userid).orElse(null);
    user.getPayments().add(payment);
    payment.setUser(user);
   trans_repo.save(payment);
   return "payment success";
}
}
