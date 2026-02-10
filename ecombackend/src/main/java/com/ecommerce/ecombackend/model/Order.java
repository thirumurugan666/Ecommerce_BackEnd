package com.ecommerce.ecombackend.model;


import java.util.Date;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int orderid;
   private int productid;
   private String ordername;
   private double orderprice;
   private int totalquantity;
   private double totalprice;
   private String orderimage;
   private Date orderdate = new Date();
   @ManyToOne
   @JoinColumn(name = "userid")
   @JsonBackReference("user-orders")
   private Users user;

   public Order(){

   }

   public int getOrderid() {
    return orderid;
   }

   public void setOrderid(int orderid) {
    this.orderid = orderid;
   }

   public String getOrdername() {
    return ordername;
   }

   public void setOrdername(String ordername) {
    this.ordername = ordername;
   }

   public double getOrderprice() {
    return orderprice;
   }

   public void setOrderprice(double orderprice) {
    this.orderprice = orderprice;
   }

   public int getTotalquantity() {
    return totalquantity;
   }

   public void setTotalquantity(int totalquantity) {
    this.totalquantity = totalquantity;
   }

   public double getTotalprice() {
    return totalprice;
   }

   public void setTotalprice(double totalprice) {
    this.totalprice = totalprice;
   }

   public Date getOrderdate() {
    return orderdate;
   }

   public void setOrderdate(Date orderdate) {
    this.orderdate = orderdate;
   }

   public Users getUser() {
    return user;
   }

   public void setUser(Users user) {
    this.user = user;
   }
   public int getProductid() {
    return productid;
}

   public void setProductid(int productid) {
    this.productid = productid;
   }

   public String getOrderimage() {
    return orderimage;
   }

   public void setOrderimage(String orderimage) {
    this.orderimage = orderimage;
   }
   

   
}
