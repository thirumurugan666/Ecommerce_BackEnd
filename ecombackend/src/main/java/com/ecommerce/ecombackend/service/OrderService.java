package com.ecommerce.ecombackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ecommerce.ecombackend.exception.OrderNotAvaliable;
import com.ecommerce.ecombackend.exception.ProductNotFound;
import com.ecommerce.ecombackend.exception.QuantityNotAvaliable;
import com.ecommerce.ecombackend.exception.UserNotFound;
import com.ecommerce.ecombackend.model.Order;
import com.ecommerce.ecombackend.model.Payment;
import com.ecommerce.ecombackend.model.Product;
import com.ecommerce.ecombackend.model.Users;
import com.ecommerce.ecombackend.repository.OrderRepo;
import com.ecommerce.ecombackend.repository.ProductRepo;
import com.ecommerce.ecombackend.repository.TransactionRepo;
import com.ecommerce.ecombackend.repository.UserRepo;

@Service
public class OrderService {
   @Autowired
    private TransactionRepo trans_repo;
   @Autowired
    private OrderRepo order_repo;
   @Autowired
    private ProductRepo product_repo;
   @Autowired
    private UserRepo user_repo;
   @Autowired
   PaymentService paymentservice;
   @Autowired
   EmailService emailService;

    public ResponseEntity<String> orderNow(Order order, int userid,int productid) {
       Product OrderedProduct = product_repo.findById(productid).orElse(null);
       Users user = user_repo.findById(userid).orElse(null);
       if(OrderedProduct==null)
       {
          throw new ProductNotFound("Product " + productid + " Not Found");
       }
       else if(order.getTotalquantity()>OrderedProduct.getProductstock())
       {
          throw new QuantityNotAvaliable("Product Quantity not avaliable...");
       }
       else if(user==null)
       {
          throw new UserNotFound("User not Found");
       }
       else
       {
            order.setOrdername(OrderedProduct.getProductname());
            order.setOrderprice(OrderedProduct.getProductprice());
            order.setTotalquantity(order.getTotalquantity());
            order.setTotalprice(order.getTotalquantity()*OrderedProduct.getProductprice());
            order.setProductid(OrderedProduct.getProductid());
            order.setOrderimage(OrderedProduct.getProductimage());
            user.getOrders().add(order);
            order.setUser(user);  
            order_repo.save(order);
            emailService.sendEmail(order);
            paymentservice.makePayment(userid , order.getOrderid() , order.getTotalprice()); 
            OrderedProduct.setProductstock(OrderedProduct.getProductstock()-order.getTotalquantity());
            product_repo.save(OrderedProduct);
            return ResponseEntity.status(201).body("Product ordered successfully....");
       }

}

    public ResponseEntity<String> deleteorder(int orderid) {
        Order order = order_repo.findById(orderid).orElse(null);
        Payment payment = trans_repo.findByOrderid(orderid);
        Product product = product_repo.findById(order.getProductid()).orElse(null);
        if(order==null)
            throw new OrderNotAvaliable("order " + orderid +" not found");
        
        else
        {
        payment.setPaymentstatus("Returned in 5 working days");
        trans_repo.save(payment);
        product.setProductstock(product.getProductstock()+order.getTotalquantity());
        order_repo.deleteById(orderid);
        return ResponseEntity.status(204).body("Order Deleted successfully....");
        }
    }


}