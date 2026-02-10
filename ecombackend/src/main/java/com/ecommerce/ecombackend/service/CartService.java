package com.ecommerce.ecombackend.service;


import java.util.ArrayList;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ecommerce.ecombackend.exception.CartNotFound;
import com.ecommerce.ecombackend.exception.ProductNotFound;
import com.ecommerce.ecombackend.exception.UserNotFound;
import com.ecommerce.ecombackend.model.Cart;
import com.ecommerce.ecombackend.model.Order;
import com.ecommerce.ecombackend.model.Product;
import com.ecommerce.ecombackend.model.Users;
import com.ecommerce.ecombackend.repository.CartRepo;
import com.ecommerce.ecombackend.repository.ProductRepo;
import com.ecommerce.ecombackend.repository.UserRepo;

import jakarta.transaction.Transactional;

@Service
public class CartService {
   
    // @Autowired
    // private OrderRepo order_repo;
    @Autowired
    private CartRepo cart_repo;
    @Autowired
    private UserRepo user_repo;
    @Autowired
    private ProductRepo product_repo;
    @Autowired
    private OrderService orderservice;
    public ResponseEntity<String> addCartProduct(Cart cart, int userid, int productid) {
        Users user = user_repo.findById(userid).orElse(null);
        Product product = product_repo.findById(productid).orElse(null);
        if(user==null)
        {
            throw new UserNotFound("User " + userid + " not found");
        }
        else if(product==null)
        {
            throw new ProductNotFound("Product " + productid + " not found");
        }
        else
        {
        cart.setCartname(product.getProductname());  
        cart.setCartprice(product.getProductprice());
        cart.setCarttotalprice(product.getProductprice()*cart.getQuantity());
        cart.setProductid(productid);
        cart.setQuantity(cart.getQuantity());
        cart.setCartimage(product.getProductimage());
        cart.setUser(user);
        user.getCarts().add(cart); 
        cart_repo.save(cart);
        return  ResponseEntity.status(201).body("Added to cart successfully...");
        }


        
    }
    public ResponseEntity<String> delete(int cartid) {
        Cart excart = cart_repo.findById(cartid).orElse(null);
        if(excart==null)
        {
           throw new CartNotFound("Cart " + cartid + " not found");
        }
        else
        {
           cart_repo.deleteById(cartid);
           return ResponseEntity.status(204).body("Deleted successfully");
        }
        
    }
    public ResponseEntity<String> CartOrder(int cartid) {
       Cart cart = cart_repo.findById(cartid).orElse(null);
       if(cart==null)
       {
          throw new CartNotFound("Cart " + cartid+" not found");
       }
       else
       {
        Order order = new Order();
        order.setTotalquantity(cart.getQuantity());
        orderservice.orderNow(order, cart.getUser().getUserid() ,cart.getProductid());
        cart_repo.deleteById(cartid);
        return ResponseEntity.status(200).body("Ordered successfully...");
       }
       
    }
    @Transactional
    public ResponseEntity<String> orderAll(int userid)
    {
        Users user = user_repo.findById(userid).orElse(null);
        if(user==null)
        {
            throw new UserNotFound("User " + userid + " not found");
        }
        else
        {
            List<Cart> cartItems= new ArrayList<>(user.getCarts());
            for(Cart cart:cartItems)
            {
                Order order = new Order();
                order.setTotalquantity(cart.getQuantity());
                orderservice.orderNow(order , cart.getUser().getUserid() , cart.getProductid());
                user.getCarts().remove(cart);
            }
                return ResponseEntity.status(200).body("ordered successfully...");
        }
    }
}
    
