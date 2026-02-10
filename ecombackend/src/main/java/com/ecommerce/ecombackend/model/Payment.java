package com.ecommerce.ecombackend.model;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int paymentid;
   private double paymentprice;
   private Date paymentdate = new Date();
   private String paymentstatus;
   private int orderid;
   @ManyToOne
   @JoinColumn(name="userid")
   @JsonBackReference("user-payment")
   private Users user;
   
    public int getOrderid() {
    return orderid;
}
   public void setOrderid(int orderid) {
    this.orderid = orderid;
   }
   public int getPaymentid() {
    return paymentid;
   }
   public void setPaymentid(int paymentid) {
    this.paymentid = paymentid;
   }
   public double getPaymentprice() {
    return paymentprice;
   }
   public void setPaymentprice(double paymentprice) {
    this.paymentprice = paymentprice;
   }
   public Date getPaymentdate() {
    return paymentdate;
   }
   public void setPaymentdate(Date paymentdate) {
    this.paymentdate = paymentdate;
   }
   public String getPaymentstatus() {
    return paymentstatus;
   }
   public void setPaymentstatus(String paymentstatus) {
    this.paymentstatus = paymentstatus;
   }
   public Users getUser() {
    return user;
   }
   public void setUser(Users user) {
    this.user = user;
   }

   public Payment(){

   }
}
