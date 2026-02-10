package com.ecommerce.ecombackend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int cartid;
  private String cartname;
  private double cartprice;
  private int quantity;
  private double carttotalprice;
  private int productid;
  private String cartimage;
  @ManyToOne
  @JoinColumn(name = "userid")
  @JsonBackReference("user-cart")
  private Users user;

  public Cart(){

  }
  

  public int getCartid() {
    return cartid;
  }

  public void setCartid(int cartid) {
    this.cartid = cartid;
  }

  public String getCartname() {
    return cartname;
  }

  public void setCartname(String cartname) {
    this.cartname = cartname;
  }

  public double getCartprice() {
    return cartprice;
  }

  public void setCartprice(double cartprice) {
    this.cartprice = cartprice;
  }

  public int getQuantity() {
    return quantity;
  }

  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }

  public double getCarttotalprice() {
    return carttotalprice;
  }

  public void setCarttotalprice(double carttotalprice) {
    this.carttotalprice = carttotalprice;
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


  public String getCartimage() {
    return cartimage;
  }


  public void setCartimage(String cartimage) {
    this.cartimage = cartimage;
  }
  
   
}
