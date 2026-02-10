package com.ecommerce.ecombackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.ecombackend.model.Order;


@Repository
public interface OrderRepo extends JpaRepository<Order , Integer>{

}
