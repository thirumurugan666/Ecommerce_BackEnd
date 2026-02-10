package com.ecommerce.ecombackend.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Admin {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private int adminid;
     private String adminname;
     private String adminemail;
     private String adminpassword;
     private boolean admin = true;
     
     @OneToMany(mappedBy = "admin")
     @JsonManagedReference("admin-product")
     private List<Product>products;
     public Admin(){

     }
     public int getAdminid() {
         return adminid;
     }
     public void setAdminid(int adminid) {
         this.adminid = adminid;
     }
     public String getAdminname() {
         return adminname;
     }
     public void setAdminname(String adminname) {
         this.adminname = adminname;
     }
     public String getAdminemail() {
         return adminemail;
     }
     public void setAdminemail(String adminemail) {
         this.adminemail = adminemail;
     }
     public String getAdminpassword() {
         return adminpassword;
     }
     public void setAdminpassword(String adminpassword) {
         this.adminpassword = adminpassword;
     }
     public boolean isAdmin() {
         return admin;
     }
     public void setAdmin(boolean admin) {
         this.admin = admin;
     }
     public List<Product> getProducts() {
         return products;
     }
     public void setProducts(List<Product> product) {
         this.products =  product;
     }
     
}
