package com.ecommerce.ecombackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.ecombackend.model.Users;

@Repository
public interface UserRepo extends JpaRepository<Users , Integer> {
    Users findByUseremail(String email);
}
