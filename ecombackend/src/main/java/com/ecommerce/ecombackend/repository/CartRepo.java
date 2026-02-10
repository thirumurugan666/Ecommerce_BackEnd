package com.ecommerce.ecombackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.ecombackend.model.Cart;
@Repository

public interface CartRepo extends JpaRepository<Cart , Integer> {

}
