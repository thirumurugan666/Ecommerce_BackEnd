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

import com.ecommerce.ecombackend.Dto.LoginModal;
import com.ecommerce.ecombackend.model.Admin;
import com.ecommerce.ecombackend.model.Product;
import com.ecommerce.ecombackend.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {
   @Autowired
   private AdminService admin_service;
   @PostMapping("/add")
   public ResponseEntity<String> addAdmin(@RequestBody Admin admin)
   {
      return admin_service.addAdmin(admin);
   }
   @PutMapping("/update")
   public ResponseEntity<String> updateAdmin(@RequestBody Admin admin)
   {
      return admin_service.updateAdmin(admin);
   }
   @DeleteMapping("/delete/{id}")
   public ResponseEntity<String> deleteAdmin(@PathVariable int id)
   {
      return admin_service.deleteAdmin(id);
   }
   @GetMapping("/all")
   public List<Admin> allAdmin()
   {
      return admin_service.allAdmin();
   }
   @GetMapping("/get/{adminid}")
   public ResponseEntity<Object> getAdmin(@PathVariable int adminid)
   {
        return admin_service.getAdmin(adminid);
   }
   @GetMapping("/getproduct/{adminid}")
   public ResponseEntity<List<Product>> getProduct(@PathVariable int adminid)
   {
      return admin_service.getProduct(adminid);
   }
   @PostMapping("/login")
   public ResponseEntity<Object> Adminlogin(@RequestBody LoginModal login)
   {
        return admin_service.adminsignin(login);
   }
}
