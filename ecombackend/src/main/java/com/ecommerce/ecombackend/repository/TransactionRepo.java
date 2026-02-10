package com.ecommerce.ecombackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.ecombackend.model.Payment;


@Repository
public interface TransactionRepo extends JpaRepository<Payment , Integer> {
    Payment findByOrderid(int orderid);
}
