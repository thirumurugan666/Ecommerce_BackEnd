package com.ecommerce.ecombackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.ecombackend.model.Admin;
@Repository

public interface AdminRepo extends JpaRepository<Admin , Integer>{
      Admin findByAdminemail(String email);
}
